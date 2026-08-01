const TOKEN_KEY = 'melonday_token'
const USER_KEY = 'melonday_user'

export const storage = {
  getToken(): string | null {
    return localStorage.getItem(TOKEN_KEY)
  },
  
  setToken(token: string): void {
    localStorage.setItem(TOKEN_KEY, token)
  },
  
  removeToken(): void {
    localStorage.removeItem(TOKEN_KEY)
  },
  
  getUser(): UserInfo | null {
    const user = localStorage.getItem(USER_KEY)
    return user ? JSON.parse(user) : null
  },
  
  setUser(user: UserInfo): void {
    localStorage.setItem(USER_KEY, JSON.stringify(user))
  },
  
  removeUser(): void {
    localStorage.removeItem(USER_KEY)
  },
  
  clear(): void {
    this.removeToken()
    this.removeUser()
  }
}

export interface UserInfo {
  nickname: string
  role: string
  avatar: string
}