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

      <h1>用户协议</h1>
      <p class="update-date">更新日期：2026年7月30日</p>
      <p class="update-date">生效日期：2026年7月30日</p>

      <p>欢迎使用 Melonday 瓜类百科（以下简称"本平台"）。在注册和使用本平台前，请您仔细阅读并充分理解本协议的全部内容。<strong>注册即表示您已阅读并同意本协议的全部条款。</strong></p>

      <section>
        <h2>一、服务说明</h2>
        <p>Melonday 瓜类百科是一个专注于瓜类知识分享的在线平台，提供以下服务：</p>
        <ul>
          <li>瓜类品种的浏览、搜索和详情查看</li>
          <li>瓜类品种的收藏管理</li>
          <li>瓜类品种的分类浏览和季节筛选</li>
          <li>管理员用户可进行瓜类信息的添加、编辑和删除</li>
        </ul>
      </section>

      <section>
        <h2>二、账号管理</h2>

        <h3>2.1 注册</h3>
        <ul>
          <li>您需提供有效的用户名、昵称和密码完成注册</li>
          <li>用户名至少 3 个字符，密码至少 6 个字符</li>
          <li>您应提供真实、准确的信息，并保证信息的及时更新</li>
          <li>每个用户名仅可注册一个账号</li>
        </ul>

        <h3>2.2 账号安全</h3>
        <ul>
          <li>您应对账号和密码的安全负责，不得将账号出借、转让或授权他人使用</li>
          <li>如发现账号被盗用或存在安全风险，请立即通知我们</li>
          <li>因账号保管不善造成的损失由您自行承担</li>
        </ul>

        <h3>2.3 账号注销</h3>
        <p>您可以联系平台管理员申请注销账号。账号注销后，您的个人信息将被删除或匿名化处理。</p>
      </section>

      <section>
        <h2>三、用户行为规范</h2>

        <h3>3.1 禁止行为</h3>
        <p>您在使用本平台时，不得从事以下行为：</p>
        <ul>
          <li>发布违法、色情、暴力、恐怖、赌博、诈骗等违法违规内容</li>
          <li>侵犯他人知识产权、肖像权、隐私权等合法权益</li>
          <li>利用技术手段攻击、干扰、破坏本平台的正常运行</li>
          <li>未经授权访问、获取其他用户的信息</li>
          <li>利用本平台从事任何商业性活动（未经授权）</li>
          <li>上传包含恶意代码、病毒或木马程序的文件</li>
        </ul>

        <h3>3.2 内容规范</h3>
        <ul>
          <li>您上传的图片、文字等内容应符合法律法规和公序良俗</li>
          <li>不得上传无关内容或垃圾信息</li>
          <li>平台有权对违规内容进行删除或屏蔽处理</li>
        </ul>
      </section>

      <section>
        <h2>四、知识产权</h2>
        <ul>
          <li>本平台的所有内容（包括但不限于代码、设计、图标、文字、图片等）的知识产权归本平台或相关权利人所有</li>
          <li>未经授权，不得复制、修改、传播、出售本平台的任何内容</li>
          <li>您上传的内容，您保留所有权，同时授予本平台在平台范围内展示和使用该内容的权利</li>
        </ul>
      </section>

      <section>
        <h2>五、免责声明</h2>
        <ul>
          <li>本平台提供的瓜类信息仅供参考，不构成任何专业建议</li>
          <li>本平台不保证服务不会中断或出现错误，但会尽力保障服务的稳定性和可靠性</li>
          <li>因不可抗力、系统维护、网络故障等原因导致的服务中断，本平台不承担责任</li>
          <li>您在使用本平台过程中产生的风险由您自行承担</li>
        </ul>
      </section>

      <section>
        <h2>六、服务变更与终止</h2>
        <ul>
          <li>本平台有权根据业务发展需要，变更、暂停或终止部分或全部服务</li>
          <li>如发生重大变更，我们将通过平台公告等方式通知您</li>
          <li>如您违反本协议，我们有权暂停或终止您的账号使用权限</li>
        </ul>
      </section>

      <section>
        <h2>七、协议修改</h2>
        <p>我们可能会适时修改本协议。修改后的协议将在本页面发布，并在必要时通过平台公告通知您。如您继续使用本平台，视为您同意修改后的协议。</p>
      </section>

      <section>
        <h2>八、法律适用与争议解决</h2>
        <ul>
          <li>本协议的订立、执行和解释均适用中华人民共和国法律</li>
          <li>因本协议产生的争议，双方应友好协商解决；协商不成的，任何一方均可向有管辖权的人民法院提起诉讼</li>
        </ul>
      </section>

      <section>
        <h2>九、联系我们</h2>
        <p>如果您对本协议有任何疑问或建议，请通过以下方式联系我们：</p>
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