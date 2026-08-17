# Arvana-Work-Android

Arvana-Work の Android クライアントアプリ。Kotlin + Jetpack Compose で構築されたネイティブ Android アプリケーションです。

## 技術スタック
- **Language**: Kotlin 1.9
- **UI**: Jetpack Compose + Material Design 3
- **DI**: Hilt
- **Network**: Retrofit2 + OkHttp3
- **Async**: Coroutines + Flow + ViewModel
- **Navigation**: Navigation Compose
- **Storage**: DataStore Preferences
- **minSdk**: 26 (Android 8.0+)

## 機能
- ログイン・新規登録（マイナンバー対応）
- 求人一覧・AIマッチング・求人検索・詳細・応募
- チャット一覧・メッセージ表示
- 業務メモ（スワイプ削除対応）
- 日報作成・送信・一覧
- プロフィール表示・ログアウト

## セットアップ & 起動

1. Android Studio (最新版) をインストール
2. プロジェクトを開く:
   ```bash
   cd Arvana-Work-Android
   # Android Studio で open
   ```
3. バックエンドを起動 (ポート3000)
4. `util/Constants.kt` のBASE_URLを確認（エミュレータ: 10.0.2.2、実機: PCのIPアドレス）
5. エミュレータ or 実機でビルド・実行

## API連携
- Backend URL (エミュレータ): http://10.0.2.2:3000/api/v1/
- 実機使用時: PCのローカルIPアドレスに変更
- 認証: JWT Bearer Token (DataStoreに保存)

## デザイン
- TopAppBar: 深ブルーグラデーション (#1B3A6B → #2E5EAA)
- Material Design 3カスタムカラースキーム
- 雑誌AXIS風のミニマル・洗練されたデザイン
