package com.example.codexedu.service;

import com.example.codexedu.entity.*;
import com.example.codexedu.mapper.*;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdminDataService {
  // 永久会员到期日哨兵：存这个日期表示「无限」，前台按此显示无限
  public static final String UNLIMITED_DATE = "9999-12-31";

  @Autowired private UserMapper userMapper;
  @Autowired private RoleMapper roleMapper;
  @Autowired private PermissionMapper permissionMapper;
  @Autowired private MemberPlanMapper memberPlanMapper;
  @Autowired private RedeemCodeMapper redeemCodeMapper;
  @Autowired private LevelMapper levelMapper;
  @Autowired private ToolMapper toolMapper;
  @Autowired private ToolCategoryMapper toolCategoryMapper;
  @Autowired private IpWhitelistMapper ipWhitelistMapper;

  // ----- Static data (not user-managed) -----
  private final List<CourseRow> courses = List.of(
      new CourseRow("基础", "入门 Lv.1", "Codex 环境安装与账号准备", "从 Node、Git、编辑器到项目目录，把学习环境一次配好。", 72, "Reading"),
      new CourseRow("基础", "入门 Lv.1", "提示词与上下文整理", "学会给 Codex 清晰目标、约束和验收标准。", 58, "Files"),
      new CourseRow("项目", "进阶 Lv.3", "从需求到页面交付", "用 Vue、接口 mock 和组件库完成可运行页面。", 66, "Tools"),
      new CourseRow("项目", "进阶 Lv.3", "后端接口与会员兑换", "串联角色、权限、会员等级和兑换码管理。", 49, "Ticket"),
      new CourseRow("工作流", "大师 Lv.5", "AI 结对开发工作流", "设计任务拆解、变更验证和复盘节奏。", 84, "Cpu"),
      new CourseRow("工作流", "大师 Lv.5", "上线前质量检查", "用构建、浏览器截图和交互检查降低返工。", 63, "CircleCheck")
  );

  private final List<CourseLessonRow> lessons = List.of(
      new CourseLessonRow(1, "基础", "安装 Node、Git 与编辑器", "入门", "普通用户", "准备本地开发环境，确保前端项目可以安装依赖、启动和构建。",
          List.of("安装 Node.js 20 LTS，并确认 npm 可用。", "安装 Git，用于查看变更和管理版本。", "打开项目目录，执行 npm install 和 npm run dev。")),
      new CourseLessonRow(2, "基础", "Codex 项目上下文怎么给", "入门", "普通用户", "学习把需求、约束、验收标准一次说清楚。",
          List.of("描述目标页面和用户角色。", "补充已有技术栈、接口路径和限制。", "要求 Codex 先读代码再改动，并跑构建验证。")),
      new CourseLessonRow(3, "基础", "从报错定位到最小修复", "入门", "普通用户", "用构建输出和浏览器现象定位问题。",
          List.of("先复现错误，保留关键日志。", "用 rg 搜索相关文件和调用点。", "只改和错误相关的代码，避免顺手重构。")),
      new CourseLessonRow(4, "项目", "Vue 页面拆分与接口联调", "进阶", "体验会员", "把静态页面改为真实数据驱动。",
          List.of("把静态数组迁移到 api 层。", "用 requestOrMock 保留降级数据。", "保存成功后刷新列表，并处理失败提示。")),
      new CourseLessonRow(5, "项目", "Spring Boot 会员码兑换流程", "进阶", "体验会员", "实现管理员生成兑换码、用户兑换会员的完整链路。",
          List.of("设计会员计划、兑换码、用户会员到期字段。", "生成兑换码时写入计划和过期时间。", "兑换时校验状态，更新用户会员和兑换码状态。")),
      new CourseLessonRow(6, "工作流", "后台权限与路由守卫", "高级", "月度会员", "让未登录用户只能看前台，超管才能进入后台。",
          List.of("登录成功后保存用户身份。", "路由守卫检查 roleName 是否为超级管理员。", "后台退出时清理本地身份并回到前台。")),
      new CourseLessonRow(7, "工作流", "从需求到验收的 Codex 工作流", "高级", "月度会员", "把大任务拆成后端、前端、验证三段推进。",
          List.of("先列出必须完成的业务闭环。", "每改一层就跑对应构建。", "最后用浏览器点关键按钮确认交互。"))
  );

  // ===================== Home =====================

  public NavHomeData navHome() {
    return new NavHomeData(toolCategoryMapper.findAll(), toolMapper.findAll(),
        List.of("多品类工具分类导航", "会员等级成长体系", "兑换码开通与分配", "后台运营数据看板"));
  }

  public TutorialHomeData tutorialHome() {
    return new TutorialHomeData(List.of("基础", "项目", "工作流"), courses, lessons,
        List.of("完整教程与项目案例", "会员等级成长体系", "兑换码开通与分配", "后台运营数据看板"));
  }

  // ===================== Users =====================

  @Transactional
  public AuthUser login(LoginRequest request) {
    UserRow user = findUserByUsername(request.username());
    String pwd = userMapper.findPasswordByUsername(request.username());
    if (pwd == null || !pwd.equals(request.password())) {
      throw new IllegalArgumentException("用户名或密码错误");
    }
    if (!"启用".equals(user.status())) {
      throw new IllegalArgumentException("账号已禁用");
    }
    return toAuthUser(user);
  }

  @Transactional
  public AuthUser register(RegisterRequest request, String clientIp) {
    if (userMapper.findByUsername(request.username()) != null) {
      throw new IllegalArgumentException("用户名已存在");
    }
    if (request.email() != null && !request.email().isEmpty()) {
      UserRow existing = userMapper.findByEmail(request.email());
      if (existing != null) throw new IllegalArgumentException("该邮箱已被注册");
    }
    int ipCount = userMapper.countByIpLast30Days(clientIp);
    boolean isWhitelisted = ipWhitelistMapper.countByIp(clientIp) > 0;
    if (!isWhitelisted && ipCount >= 3) {
      throw new IllegalArgumentException("该IP注册过于频繁，请稍后重试");
    }
    String trialExpiry = LocalDate.now().plusDays(3).toString();
    UserRow user = new UserRow(0, request.username(), request.nickname(), "普通用户", "体验会员", trialExpiry, "入门 Lv.1", "启用", request.email(), clientIp);
    userMapper.insert(user);
    userMapper.updatePassword(request.username(), request.password());
    return toAuthUser(userMapper.findByUsername(request.username()));
  }

  public List<UserRow> users() {
    return userMapper.findAll();
  }

  @Transactional
  public UserRow createUser(CreateUserRequest request) {
    if (userMapper.findByUsername(request.username()) != null) {
      throw new IllegalArgumentException("用户名已存在");
    }
    UserRow user = new UserRow(0, request.username(), request.nickname(), request.roleName(), request.memberPlan(), "-", request.levelName(), "启用", request.email(), "");
    userMapper.insert(user);
    userMapper.updatePassword(request.username(), "123456");
    return userMapper.findByUsername(request.username());
  }

  @Transactional
  public UserRow updateUser(long id, UpdateUserRequest request) {
    UserRow user = userMapper.findById(id);
    if (user == null) throw new IllegalArgumentException("用户不存在");
    // 改为永久会员时，到期时间置为哨兵日期（前台显示「无限」）
    String expiry = "永久会员".equals(request.memberPlan()) ? UNLIMITED_DATE : user.memberExpiresAt();
    UserRow updated = new UserRow(user.id(), user.username(), request.nickname(), request.roleName(), request.memberPlan(), expiry, request.levelName(), request.status(), user.email(), user.registeredIp());
    userMapper.update(updated);
    return updated;
  }

  @Transactional
  public UserRow authorizeUser(long id, AuthorizeUserRequest request) {
    UserRow user = userMapper.findById(id);
    if (user == null) throw new IllegalArgumentException("用户不存在");
    UserRow updated = new UserRow(user.id(), user.username(), user.nickname(), request.roleName(), user.memberPlan(), user.memberExpiresAt(), user.levelName(), user.status(), user.email(), user.registeredIp());
    userMapper.update(updated);
    return updated;
  }

  @Transactional
  public UserRow updateUserStatus(long id, String status) {
    UserRow user = userMapper.findById(id);
    if (user == null) throw new IllegalArgumentException("用户不存在");
    UserRow updated = new UserRow(user.id(), user.username(), user.nickname(), user.roleName(), user.memberPlan(), user.memberExpiresAt(), user.levelName(), status, user.email(), user.registeredIp());
    userMapper.update(updated);
    return updated;
  }

  // ===================== Roles =====================

  public List<RoleRow> roles() {
    return roleMapper.findAll();
  }

  @Transactional
  public RoleRow createRole(CreateRoleRequest request) {
    RoleRow role = new RoleRow(0, request.code(), request.name(), request.description(), request.permissionCodes());
    roleMapper.insert(role);
    long newId = roleMapper.lastInsertId();
    if (request.permissionCodes() != null) {
      for (String pc : request.permissionCodes()) {
        roleMapper.insertPermission(newId, pc);
      }
    }
    return roleMapper.findById(newId);
  }

  // ===================== Permissions =====================

  public List<PermissionRow> permissions() {
    return permissionMapper.findAll();
  }

  // ===================== Member Plans =====================

  public List<MemberPlan> plans() {
    return memberPlanMapper.findAll();
  }

  @Transactional
  public void deletePlan(long id) {
    memberPlanMapper.delete(id);
  }

  // ===================== Redeem Codes =====================

  public List<RedeemCodeRow> codes() {
    return redeemCodeMapper.findAll();
  }

  @Transactional
  public RedeemCodeRow createCode(CreateRedeemCodeRequest request) {
    RedeemCodeRow row = new RedeemCodeRow(0, request.code(), request.planName(), request.assignedBy(), "未使用", request.expiresAt());
    redeemCodeMapper.insert(row);
    return redeemCodeMapper.findByCode(request.code());
  }

  @Transactional
  public void deleteCode(long id) {
    redeemCodeMapper.delete(id);
  }

  @Transactional
  public RedeemCodeRow redeem(RedeemRequest request) {
    RedeemCodeRow code = redeemCodeMapper.findByCode(request.code());
    if (code == null) throw new IllegalArgumentException("兑换码不存在");
    if (!"未使用".equals(code.status())) throw new IllegalArgumentException("兑换码已使用");
    updateUserMembership(request.username(), code.planName(), code.expiresAt());
    redeemCodeMapper.updateStatus(code.id(), "已兑换");
    return redeemCodeMapper.findByCode(request.code());
  }

  // ===================== Tools =====================

  public List<ToolItem> adminTools() {
    return toolMapper.findAll();
  }

  @Transactional
  public ToolItem createTool(ToolItem tool) {
    ToolItem created = new ToolItem(0, tool.categoryName(), tool.name(), tool.description(), tool.icon(), tool.route(), tool.requiredPlan());
    toolMapper.insert(created);
    long newId = toolMapper.lastInsertId();
    return toolMapper.findById(newId);
  }

  @Transactional
  public ToolItem updateTool(long id, ToolItem tool) {
    ToolItem updated = new ToolItem(id, tool.categoryName(), tool.name(), tool.description(), tool.icon(), tool.route(), tool.requiredPlan());
    toolMapper.update(updated);
    return updated;
  }

  @Transactional
  public void deleteTool(long id) {
    toolMapper.delete(id);
  }

  // ===================== Levels =====================

  public List<LevelRow> levels() {
    return levelMapper.findAll();
  }

  // ===================== IP Management =====================

  public List<IpWhitelistRow> whitelistedIps() {
    return ipWhitelistMapper.findAll();
  }

  @Transactional
  public IpWhitelistRow addWhitelistIp(String ip, String note, String createdBy) {
    IpWhitelistRow row = new IpWhitelistRow(0, ip, note, createdBy, null);
    ipWhitelistMapper.insert(row);
    return row;
  }

  @Transactional
  public void removeWhitelistIp(long id) {
    ipWhitelistMapper.delete(id);
  }

  public List<java.util.Map<String, Object>> registeredIps() {
    return userMapper.countGroupByIp();
  }

  @Transactional
  public void clearUserIp(String username) {
    UserRow user = findUserByUsername(username);
    UserRow updated = new UserRow(user.id(), user.username(), user.nickname(), user.roleName(), user.memberPlan(), user.memberExpiresAt(), user.levelName(), user.status(), user.email(), "");
    userMapper.update(updated);
  }

  // ===================== Internal =====================

  private UserRow findUserByUsername(String username) {
    UserRow user = userMapper.findByUsername(username);
    if (user == null) throw new IllegalArgumentException("用户不存在");
    return user;
  }

  @Transactional
  public void updateUserMembership(String username, String planName, String expiresAt) {
    UserRow user = findUserByUsername(username);
    UserRow updated = new UserRow(user.id(), user.username(), user.nickname(), user.roleName(), planName, expiresAt, user.levelName(), user.status(), user.email(), user.registeredIp());
    userMapper.update(updated);
  }

  @Transactional
  public UserRow extendMember(long id, ExtendMemberRequest request) {
    UserRow user = userMapper.findById(id);
    if (user == null) throw new IllegalArgumentException("用户不存在");

    // 永久会员：到期时间用哨兵日期 9999-12-31 表示无限，不做日期累加（前台显示为「无限」）
    if ("永久会员".equals(request.planName())) {
      UserRow perpetual = new UserRow(user.id(), user.username(), user.nickname(), user.roleName(),
          "永久会员", UNLIMITED_DATE, user.levelName(), user.status(), user.email(), user.registeredIp());
      userMapper.update(perpetual);
      return perpetual;
    }

    LocalDate today = LocalDate.now();
    String currentExpiry = user.memberExpiresAt();
    // 从「较晚者」起算：未过期从原到期日续，已过期/无有效日期从今天起
    LocalDate base = today;
    if (currentExpiry != null && !currentExpiry.equals("-") && !currentExpiry.isEmpty() && !currentExpiry.equals("无限")) {
      try {
        LocalDate parsed = LocalDate.parse(currentExpiry);
        if (parsed.isAfter(today)) base = parsed;
      } catch (Exception ignored) {
        // 解析失败按今天起算
      }
    }
    LocalDate newExpiry = addByUnit(base, request.amount(), request.unit());

    UserRow updated = new UserRow(user.id(), user.username(), user.nickname(), user.roleName(),
        request.planName(), newExpiry.toString(), user.levelName(), user.status(), user.email(), user.registeredIp());
    userMapper.update(updated);
    return updated;
  }

  // 按单位（day/month/year）累加，缺省按天
  private static LocalDate addByUnit(LocalDate base, int amount, String unit) {
    String u = unit == null ? "day" : unit.trim().toLowerCase();
    return switch (u) {
      case "year", "years", "年" -> base.plusYears(amount);
      case "month", "months", "月" -> base.plusMonths(amount);
      default -> base.plusDays(amount);
    };
  }

  private AuthUser toAuthUser(UserRow user) {
    return new AuthUser(user.id(), user.username(), user.nickname(), user.roleName(), user.memberPlan(), user.memberExpiresAt(), user.levelName(), UUID.randomUUID().toString());
  }
}
