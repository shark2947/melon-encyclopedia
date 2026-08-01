<script setup lang="ts">
import { useRouter } from 'vue-router'

const router = useRouter()

const goBack = () => {
  router.back()
}
</script>

<template>
  <div class="legal-page">
    <div class="container">
      <button class="back-btn" @click="goBack">
        <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
          <path d="M19 12H5"/>
          <path d="M12 19l-7-7 7-7"/>
        </svg>
        返回
      </button>

      <h1>隐私政策</h1>
      <p class="update-date">更新日期：2026年7月30日</p>
      <p class="update-date">生效日期：2026年7月30日</p>

      <p>欢迎使用 Melonday 瓜类百科（以下简称"本平台"）。我们深知个人信息对您的重要性，并会尽全力保护您的个人信息安全。本隐私政策旨在向您说明我们如何收集、使用、存储和保护您的个人信息，以及您享有的相关权利。</p>

      <section>
        <h2>一、我们收集的信息</h2>

        <h3>1.1 您主动提供的信息</h3>
        <ul>
          <li><strong>注册信息：</strong>当您注册账号时，我们会收集您的用户名、密码（加密存储）和昵称。</li>
          <li><strong>收藏信息：</strong>当您收藏瓜类条目时，我们会记录您的收藏记录，以便为您提供个性化服务。</li>
        </ul>

        <h3>1.2 我们自动收集的信息</h3>
        <ul>
          <li><strong>日志信息：</strong>当您使用本平台时，系统会自动记录操作日志，包括操作时间、操作类型、IP 地址等，用于安全审计和问题排查。</li>
          <li><strong>浏览记录：</strong>我们会记录瓜类条目的浏览次数，以优化内容推荐。</li>
        </ul>
      </section>

      <section>
        <h2>二、信息的使用目的</h2>
        <p>我们收集的信息将用于以下目的：</p>
        <ul>
          <li>为您提供账号注册、登录和身份验证服务</li>
          <li>为您提供瓜类百科的浏览、搜索和收藏功能</li>
          <li>保障平台安全，防止恶意攻击和滥用</li>
          <li>优化和改进平台的内容和服务质量</li>
        </ul>
      </section>

      <section>
        <h2>三、信息的存储与保护</h2>

        <h3>3.1 存储方式</h3>
        <ul>
          <li>您的密码采用 <strong>BCrypt 加密算法</strong> 进行单向加密存储，任何人（包括平台管理员）均无法获取您的明文密码。</li>
          <li>登录认证采用 <strong>JWT（JSON Web Token）</strong> 技术，Token 有效期为 24 小时，过期后需重新登录。</li>
        </ul>

        <h3>3.2 安全措施</h3>
        <ul>
          <li>我们采用业界通行的安全技术和措施保护您的个人信息，防止数据遭到未经授权的访问、公开披露、使用、修改或丢失。</li>
          <li>所有 API 接口均通过 HTTPS 加密传输（生产环境建议配置）。</li>
          <li>管理员接口需要特定的角色权限才能访问。</li>
        </ul>
      </section>

      <section>
        <h2>四、信息的共享与披露</h2>
        <p>我们<strong>不会</strong>将您的个人信息出售或分享给任何第三方，除非：</p>
        <ul>
          <li>获得您的明确同意</li>
          <li>根据法律法规的要求或行政、司法机关的强制性要求</li>
          <li>为保护本平台及其用户的合法权益</li>
        </ul>
      </section>

      <section>
        <h2>五、您的权利</h2>
        <p>根据相关法律法规，您享有以下权利：</p>
        <ul>
          <li><strong>查阅权：</strong>您可以查看您的个人资料信息</li>
          <li><strong>更正权：</strong>如发现个人信息有误，您可以联系我们进行更正</li>
          <li><strong>删除权：</strong>您可以申请注销账号，我们将删除您的相关个人信息</li>
          <li><strong>撤回同意：</strong>您可以随时撤回对本隐私政策的同意</li>
        </ul>
      </section>

      <section>
        <h2>六、Cookie 和本地存储</h2>
        <p>本平台使用浏览器的 <strong>localStorage</strong> 存储您的登录令牌（Token）和基本信息，以便您在使用过程中保持登录状态。这些信息仅存储在您的浏览器本地，不会上传到服务器（除 Token 外的认证验证）。您可以通过浏览器设置清除这些数据。</p>
      </section>

      <section>
        <h2>七、未成年人保护</h2>
        <p>本平台主要面向一般用户，未专门针对未成年人设计。如果您是未成年人，请在监护人的指导下使用本平台。</p>
      </section>

      <section>
        <h2>八、隐私政策的更新</h2>
        <p>我们可能会适时更新本隐私政策。更新后的版本将在本页面发布，并在必要时通过平台公告通知您。建议您定期查看本页面以了解最新内容。</p>
      </section>

      <section>
        <h2>九、联系我们</h2>
        <p>如果您对本隐私政策有任何疑问、意见或建议，请通过以下方式联系我们：</p>
        <ul>
          <li>发送邮件至项目维护者:MelondayShark@foxmail.com</li>
        </ul>
      </section>
    </div>
  </div>
</template>

<style scoped>
.legal-page {
  min-height: 100vh;
  background: linear-gradient(180deg, #EEF2FF 0%, #F8FAFC 100%);
  padding: var(--spacing-2xl) 20px;
}

.container {
  max-width: 800px;
  margin: 0 auto;
}

.back-btn {
  display: inline-flex;
  align-items: center;
  gap: var(--spacing-xs);
  background: transparent;
  border: 1px solid var(--border-color);
  border-radius: var(--radius-lg);
  padding: var(--spacing-sm) var(--spacing-lg);
  font-size: var(--font-sm);
  color: var(--text-secondary);
  cursor: pointer;
  transition: all var(--transition-fast);
  margin-bottom: var(--spacing-xl);
}

.back-btn:hover {
  border-color: var(--primary-color);
  color: var(--primary-color);
}

.back-btn svg {
  width: 16px;
  height: 16px;
}

h1 {
  font-size: var(--font-3xl);
  font-weight: 700;
  color: var(--text-primary);
  margin-bottom: var(--spacing-sm);
}

.update-date {
  font-size: var(--font-sm);
  color: var(--text-muted);
  margin-bottom: var(--spacing-xs);
  margin-top: 0;
}

.update-date + p {
  margin-top: var(--spacing-lg);
}

p {
  font-size: var(--font-base);
  color: var(--text-secondary);
  line-height: 1.8;
  margin-bottom: var(--spacing-md);
}

section {
  margin-top: var(--spacing-2xl);
}

h2 {
  font-size: var(--font-xl);
  font-weight: 600;
  color: var(--text-primary);
  margin-bottom: var(--spacing-md);
  padding-bottom: var(--spacing-sm);
  border-bottom: 2px solid var(--primary-light);
}

h3 {
  font-size: var(--font-base);
  font-weight: 600;
  color: var(--text-primary);
  margin-top: var(--spacing-lg);
  margin-bottom: var(--spacing-sm);
}

ul {
  padding-left: var(--spacing-xl);
  margin-bottom: var(--spacing-md);
}

li {
  font-size: var(--font-base);
  color: var(--text-secondary);
  line-height: 1.8;
  margin-bottom: var(--spacing-xs);
}

strong {
  color: var(--text-primary);
}

@media (max-width: 768px) {
  h1 {
    font-size: var(--font-2xl);
  }

  .legal-page {
    padding: var(--spacing-xl) 16px;
  }
}
</style>