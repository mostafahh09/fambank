# راهنمای ساخت مجدد APK بانک حقیقی

## پیش‌نیازها
- JDK 17 یا جدیدتر (تست‌شده با OpenJDK 21)
- Android SDK: platform android-35 + build-tools 35.0.0 + platform-tools
- Gradle 8.9 (یا بالاتر، سازگار با AGP 8.7.3)

## ساخت
```bash
# متغیر محیطی SDK را ست کنید
export ANDROID_HOME=/path/to/android-sdk

cd family-fund-android
gradle assembleRelease        # یا: gradle assembleDebug
```

خروجی: `app/build/outputs/apk/release/app-release.apk`

## امضای نسخه
- فایل `release.keystore` با alias `bankhaghighi` در ریشه پروژه است.
- رمزها در `keystore.properties` هستند.
- **خیلی مهم:** برای انتشار نسخه‌های بعدی باید از همین keystore استفاده شود؛ در غیر این صورت کاربران نمی‌توانند آپدیت را روی نسخه قبلی نصب کنند. فایل keystore و رمزها را گم نکنید و آن‌ها را در هیچ ریپوی عمومی قرار ندهید.

## نکات فنی
- اپ یک WebView است که نسخه آنلاین را از `https://mostafahh09.github.io/fambank/` بارگذاری می‌کند (در `MainActivity.java` ثابت `ONLINE_URL`).
- در نبود اینترنت، به‌صورت خودکار به نسخه داخلی `assets/index.html` (همگام با نسخه وب) برمی‌گردد.
- داده‌ها در localStorage همان اپ ذخیره می‌شوند؛ بین نسخه اندروید و نسخه مرورگر/PWA مشترک نیستند. برای انتقال داده از «پشتیبان‌گیری JSON» در تنظیمات برنامه استفاده کنید.
- برای تغییر آیکون یا نام اپ: آیکون‌ها در `app/src/main/res/mipmap-*` و نام در `AndroidManifest.xml` است.
