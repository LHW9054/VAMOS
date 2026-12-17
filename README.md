<img src="docs/banner.png" width="100%" alt="VAMOS">

# VAMOS

<img src="https://img.shields.io/badge/Java-E76F00?style=flat-square&logo=openjdk&logoColor=white" alt="Java">
<img src="https://img.shields.io/badge/Spring%20Boot-6DB33F?style=flat-square&logo=springboot&logoColor=white" alt="Spring Boot">
<img src="https://img.shields.io/badge/JPA-59666C?style=flat-square&logo=hibernate&logoColor=white" alt="JPA">
<img src="https://img.shields.io/badge/Thymeleaf-005F0F?style=flat-square&logo=thymeleaf&logoColor=white" alt="Thymeleaf">
<img src="https://img.shields.io/badge/Oracle-C74634?style=flat-square" alt="Oracle">

[日本語](#日本語) | [한국어](#한국어)

## 日本語

サッカーの日程や順位を見ながら交流するコミュニティサイトとして企画しました。現在は会員機能まで実装しています。

| | |
|---|---|
| **練習した技術** | Spring Boot と JPA、メール認証、Service の分離 |
| **期間** | 2025.04 〜 2025.05 |
| **人数** | 1名 |
| **技術** | Java 17, Spring Boot 2.7, JPA, Thymeleaf, Oracle |
| **状態** | 会員機能まで完成。順位表は画面のみ、日程・掲示板・チャットは未実装 |

### 🙋 担当したこと

- 会員登録（ID重複確認、メール認証）
- ログイン・ログアウト
- ID検索、仮パスワードのメール送信

### 💡 ポイント

- パスワードはユーザーごとのソルトと SHA-512 で保存します
- メール認証が終わるまで登録ボタンを押せません
- Controller は受け答えだけにし、処理は Service にまとめました

### 🖼️ 画面

| ログイン | 会員登録 |
|---|---|
| ![ログイン](docs/login.png) | ![会員登録](docs/signup.png) |

| ID・パスワード検索 |
|---|
| ![ID・パスワード検索](docs/find.png) |


### 🚀 動かし方

```bash
./gradlew bootRun --args='--spring.profiles.active=demo'
```

http://localhost:8080/login を開きます。`demo` は H2 を使うため Oracle は不要です。メール送信には `application-local.properties` の設定が必要です。

### 📝 振り返り

- 動くことを優先して書き進めた結果、途中で自分でも直しにくいコードになりました。そこで一度止まり、パッケージと Service を整理し直しました
- 機能を増やす前に、コードの流れを理解しておくことの大切さを実感しました

---

## 한국어

축구 일정과 순위를 보며 소통하는 커뮤니티 사이트로 기획했습니다. 현재 회원 기능까지 구현했습니다.

| | |
|---|---|
| **연습한 기술** | Spring Boot와 JPA, 이메일 인증, Service 분리 |
| **기간** | 2025.04 ~ 2025.05 |
| **인원** | 1명 |
| **기술** | Java 17, Spring Boot 2.7, JPA, Thymeleaf, Oracle |
| **상태** | 회원 기능까지 완성. 순위표는 화면만 있고 일정·게시판·채팅은 미구현 |

### 🙋 담당한 부분

- 회원가입 (아이디 중복 확인, 이메일 인증)
- 로그인·로그아웃
- 아이디 찾기, 임시 비밀번호 메일 발송

### 💡 포인트

- 비밀번호는 사용자별 솔트와 SHA-512로 저장합니다
- 이메일 인증이 끝나야 가입 버튼이 눌립니다
- Controller는 요청과 응답만 맡고 처리는 Service로 모았습니다

### 🖼️ 화면

| 로그인 | 회원가입 |
|---|---|
| ![로그인](docs/login.png) | ![회원가입](docs/signup.png) |

| 아이디·비밀번호 찾기 |
|---|
| ![아이디·비밀번호 찾기](docs/find.png) |


### 🚀 실행 방법

```bash
./gradlew bootRun --args='--spring.profiles.active=demo'
```

http://localhost:8080/login 에서 확인합니다. `demo`는 H2를 써서 Oracle이 필요 없습니다. 메일 발송에는 `application-local.properties` 설정이 필요합니다.

### 📝 돌아보며

- 돌아가는 것부터 만들다 보니 중간에 저도 고치기 어려운 코드가 됐습니다. 그래서 멈추고 패키지와 Service를 다시 정리했습니다
- 기능을 늘리기 전에 코드 흐름을 이해하는 것이 중요하다고 느꼈습니다
