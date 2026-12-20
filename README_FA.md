<div align="center" dir="ltr">

<h1>SIMORGH VPN</h1>

**3.0.0 · Aurora Glass**

![Android 10+](https://img.shields.io/badge/Android-10%2B-176B51) ![ABI arm64-v8a](https://img.shields.io/badge/ABI-arm64--v8a-35445C) ![Xray](https://img.shields.io/badge/Xray-26.12.15-26569C) ![NipoVPN](https://img.shields.io/badge/NipoVPN-3.2.0-6947A5)

[English](README.md) · [فارسی](README_FA.md) · [Telegram](https://t.me/pingplas_channel)

</div>

<div dir="rtl" align="right">

**سیمورغ** یک کلاینت VPN اندروید با ۹ روش اتصال است. برای تست کانفیگ‌های اشتراک از **Free V2Ray**، برای مقایسهٔ مسیرهای شبکه از **MSP** و برای اتصال به سرور شخصی از موتور سازگار با پروفایل خود استفاده کنید.

## شروع سریع

۱. فایل APK نسخهٔ منتشرشده را روی دستگاه مجهز به پردازندهٔ ARM64 با اندروید ۱۰ یا بالاتر نصب کنید.

۲. در بخش **Free V2Ray** روی **Update** بزنید. با **Ping All** کانفیگ‌ها را آزمایش کنید و یکی از موارد پاسخ‌گو را انتخاب کنید.

۳. روی **Connect** بزنید و درخواست مجوز VPN اندروید را تأیید کنید. پیش از تغییر موتور، اتصال فعلی را قطع کنید.

> اتصال به یک مسیر شبکهٔ فعال نیاز دارد. پینگ موفق به‌تنهایی دسترسی به همهٔ مقصدها را تضمین نمی‌کند.

## روش‌های اتصال

| بخش | گزینه‌های اتصال |
| --- | --- |
| 🌐 Core Tunnels | MSP · Free V2Ray · ServerLess |
| 🛡️ DPI Bypass & Obfuscation | SNI Spoofing · Desync · NipoVPN |
| 📡 DNS Engines | DNSTT SSH · SoarDNS · MasterDNS |

- با دکمهٔ خورشید و ماه در بالای صفحه بین حالت روشن و تاریک جابه‌جا شوید. برنامه انتخابتان را برای اجرای بعدی ذخیره می‌کند.
- لینک کانال تلگرام در پایین صفحهٔ اصلی، زیر شمارهٔ نسخه قرار گرفته است.

## 🛡️ از Fragment به SNI Spoofing

نام، آدرس و کانفیگ پروفایل‌های قبلی حفظ می‌شوند. تنظیمات قدیمی Fragment کنار گذاشته می‌شوند و برای هر پروفایل می‌توانید دامنهٔ SNI، مقدار TTL و متن کامل `dialMode` را جداگانه تغییر دهید.

- **Profiles** برای افزودن، انتخاب، ویرایش، حذف و تست پینگ پروفایل‌هاست. برای تغییر نام هم از همان فیلد **Profile Name** استفاده کنید.
- **Settings** امکان انتخاب TTL خودکار یا دستی از ۱ تا ۲۵۵، ویرایش مستقیم `dialMode` و بازگشت به مقدار پیش‌فرض را فراهم می‌کند.
- تست پینگ از مسیر Xray همان پروفایل انجام می‌شود. در صورت شکست، پینگ مستقیم سرور به‌جای نتیجهٔ تونل نمایش داده نمی‌شود.

> 💡 اگر از نسخهٔ ۲.۰.۱ ارتقا می‌دهید، پینگ پروفایل‌های قبلی را دوباره بگیرید. این بخش برای اتصال‌های TCP با TLS یا REALITY طراحی شده است.

## 📡 دو گزینهٔ جدید در DNS Engines

**DNSTT SSH** از UDP، DoH و DoT برای ارتباط DNS پشتیبانی می‌کند. با زدن **Connect**، برنامه مقادیر فعلی فرم را ذخیره می‌کند. رمز SSH با Android Keystore رمزگذاری می‌شود.

> 🔑 سرور DNSTT باید به SSH متصل باشد. کلید میزبان SSH در اولین اتصال موفق ثبت می‌شود و در اتصال‌های بعدی بررسی خواهد شد. نیازی به وارد کردن دستی اثر انگشت نیست.

**SoarDNS** تنظیمات اصلی دامنه، کلید عمومی سرور و فهرست DNSها را از **Advance Settings** جدا می‌کند. این بخش ۱۱ گزینه دارد که شامل چهار حالت TCP، اندازهٔ درخواست و پاسخ، تعداد درخواست‌ها و جریان‌های هم‌زمان، بافرها و زمان انتظار است. با **Reset to defaults** می‌توانید مقادیر پیش‌فرض را برگردانید.

در هر دو صفحه، **Log** مستقل از تنظیمات باز می‌شود. دکمهٔ اتصال هنگام شروع **Cancel** و پس از اتصال **Disconnect** را نشان می‌دهد. برنامه وضعیت را مستقیماً از سرویس VPN می‌گیرد تا پس از قطع ناگهانی، دکمه در وضعیت قبلی نماند.

## ⚙️ هسته‌ها و سازگاری کانفیگ‌ها

- **Xray** از نسخهٔ `26.6.27` به `26.12.15` ارتقا یافت. پینگ و اتصال Free V2Ray اکنون تنظیمات قدیمی VLESS، VMess، Trojan، Shadowsocks، SOCKS و HTTP را به قالب جدید هسته تبدیل می‌کنند.
- **ServerLess** اکنون دستهٔ `CATEGORY-AI-RU` را در GeoSite دارد. نبود این دسته باعث می‌شد بعضی کانفیگ‌ها پیش از باز شدن پورت محلی متوقف شوند.
- **NipoVPN** به نسخهٔ `3.2.0` ارتقا یافت. گزینهٔ AES به پروفایل‌ها اضافه شد و ساختار YAML به‌روز شد. مقدار AES را با تنظیمات سرور هماهنگ کنید.

## راهنمای پروفایل‌ها

حالت **ServerLess** از کانفیگ داخلی برنامه استفاده می‌کند. گزینهٔ **Desync** در گروه **DPI Bypass & Obfuscation** قرار دارد. برای **NipoVPN** لینک `nipovpn://` را وارد کنید و پیش از اتصال، آدرس سرور، پورت و گزینهٔ AES را بررسی کنید.

<details dir="rtl">
<summary><strong>MSP</strong></summary>

صفحه **MSP** بخش اصلی برای شرایط خاص شبکه ایران است.

این بخش برای زمانی طراحی شده که اینترنت بین‌الملل مسدود، شدیداً محدود یا ناپایدار است اما اینترانت ملی، شبکه داخلی یا مسیرهای داخلی هنوز در دسترس هستند. در این حالت MSP با موتور **RKh-MSP**، اسکن IP، انتخاب SNI و ساخت مسیر تلاش می‌کند راهی برای دسترسی ایجاد کند.

> ✅ **MSP برای شرایط اینترانت ملی ایران، قطعی کامل اینترنت بین‌الملل و محدودیت شدید اینترنت مناسب است، به شرطی که شبکه داخلی یا مسیر مورد نیاز هنوز در دسترس باشد.**

### قابلیت‌های MSP

- موتور **RKh-MSP**
- انتخاب ISP
- انتخاب SNI
- اسکن IP روی پورت 443
- پشتیبانی از IP دستی
- انتخاب سرعت اسکن
- انتخاب حداکثر تعداد IP
- حالت Proxy
- حالت VPN
- پراکسی داخلی SOCKS5
- پراکسی داخلی HTTP
- Next IP
- Ping All برای IPهای سالم
- Routing Strategy
- CF Config برای VLESS
- نمایش مسیر فعال
- شمارنده‌های Scanned / Clean / Saved
- نمایش زنده سرعت
- اسکن پس‌زمینه
- خروج خود SIMORGH از تونل VPN برای اسکن دقیق‌تر

### Proxy Mode در MSP

در **Proxy Mode** برنامه فقط پراکسی محلی را اجرا می‌کند.

پورت‌ها:

<div dir="ltr" align="left">

```text
SOCKS5: 127.0.0.1:9990
HTTP:   127.0.0.1:9991
```

</div>

Proxy Mode مناسب است برای:

- استفاده از SIMORGH با برنامه‌هایی مثل v2rayNG
- تست مسیر RKh-MSP بدون اجرای VPN کامل اندروید
- دیباگ
- زمانی که فقط پراکسی محلی لازم است

### VPN Mode در MSP

در **VPN Mode** تمام ترافیک اندروید از SIMORGH عبور می‌کند.

جریان کلی:

<div dir="ltr" align="left">

```text
Android TUN
   ↓
tun2socks
   ↓
Xray
   ↓
Local RKh-MSP Proxy
   ↓
Clean IP Pool
```

</div>

VPN Mode مناسب است برای:

- تونل کامل دستگاه
- اتصال مستقیم از داخل SIMORGH
- استفاده از IPهای سالم پیدا شده
- استفاده ساده‌تر نسبت به Proxy Mode

### تنظیمات MSP

تنظیمات از آیکن Settings در دسترس هستند.

#### ISP

انتخاب ISP برای اسکن IP.

پیش‌فرض:

<div dir="ltr" align="left">

```text
AbrArvan CDN and IaaS
```

</div>

#### SNI

انتخاب مقدارهای SNI برای تست TLS.

پیش‌فرض:

<div dir="ltr" align="left">

```text
chatgpt.com
```

</div>

#### Manual IP

می‌توانید IP، CIDR یا بازه IP را به صورت دستی وارد کنید.

وقتی Manual IP فعال باشد:

- اسکن رنج ISP رد می‌شود
- IPهای دستی توسط برنامه تست می‌شوند
- فقط IPهای واردشده بررسی می‌شوند

#### Scan

گزینه‌های اسکن:

- Slow
- Normal
- Fast
- Max IPs

حداکثر پیش‌فرض:

<div dir="ltr" align="left">

```text
33000
```

</div>

#### Proxy

انتخاب پروتکل پراکسی محلی:

- SOCKS5
- HTTP

#### Route

استراتژی‌های Route:

| گزینه | توضیح |
|---|---|
| Default | IPهای سالم/ذخیره‌شده را برای هاست مقصد تست می‌کند و مسیر کارکرده را نگه می‌دارد |
| Random | انتخاب تصادفی از IPهای سالم |
| Round Robin | چرخش بین IPهای سالم |
| Least Loss | انتخاب مسیر با خطای کمتر |
| Lowest Latency | انتخاب مسیر با کمترین latency |
| Hybrid Score | ترکیب کیفیت، latency و خطا برای انتخاب بهتر |

</details>

<details dir="rtl">
<summary><strong>CF Config</strong></summary>

**CF Config** داخل صفحه MSP قرار دارد.

این بخش برای کانفیگ‌های Cloudflare VLESS WS TLS طراحی شده است.

عنوان نمایشی:

<div dir="ltr" align="left">

```text
CF Config
Cloudflare VLESS WS TLS Config
```

</div>

### قابلیت‌های CF Config

- فعال/غیرفعال کردن CF Config
- وارد کردن کانفیگ VLESS
- استفاده از IPهای سالم حاصل از اسکن MSP
- تست latency برای IPها
- دکمه **Latency All**
- دکمه **Connect**
- مرتب‌سازی بر اساس latency
- جایگزینی فقط address کانفیگ VLESS با IP انتخاب‌شده

> در CF Config فقط address کانفیگ VLESS با IP سالم جایگزین می‌شود. SNI، Host و Path از کانفیگ اصلی باقی می‌مانند.

</details>

<details dir="rtl">
<summary><strong>NipoVPN</strong></summary>

صفحه **NipoVPN** از پروفایل‌های `nipovpn://` و اتصال Native NipoVPN پشتیبانی می‌کند.

هسته NipoVPN داخل برنامه قرار دارد و کانفیگ پیش‌فرض آن داخل SIMORGH مدیریت می‌شود.

### جریان ترافیک NipoVPN

<div dir="ltr" align="left">

```text
Android VPN TUN
   ↓
tun2socks
   ↓
Xray local SOCKS inbound
   ↓
Xray SOCKS outbound
   ↓
NipoVPN SOCKS5 Agent
```

</div>

پورت داخلی NipoVPN:

<div dir="ltr" align="left">

```text
127.0.0.1:9992
```

</div>

نمایش در UI:

<div dir="ltr" align="left">

```text
SOCKS5 9992 → XRAY
```

</div>

### قابلیت‌های NipoVPN

- تب اختصاصی **NipoVPN**
- اتصال NipoVPN Agent
- وارد کردن لینک `nipovpn://`
- دکمه **Add Profile**
- لیست پروفایل‌ها
- انتخاب پروفایل
- ویرایش پروفایل با آیکن مداد
- خروجی/کپی پروفایل با آیکن کپی
- حذف پروفایل
- ذخیره پروفایل
- تست سرور NipoVPN
- Reset کانفیگ
- نمایش Ping
- نمایش Nipo Server
- نمایش SOCKS5 محلی
- وضعیت `NipoVPN connected`
- Google DNS
- خروج خود برنامه از loop تونل VPN

### فیلدهای قابل ویرایش NipoVPN

بعد از وارد کردن پروفایل، این فیلدها قابل ویرایش هستند:

- Name
- Token
- Protocol
- Fake URLs
- Methods
- Endpoints
- Timeout
- Pull Timeout
- Tunnel Enable
- Connection Reuse
- TLS Enable
- TLS Verify Peer
- TLS Cert File
- TLS Key File
- TLS CA File
- Log Level
- Server IP
- Server Port
- HTTP Version
- User Agent

</details>

<details dir="rtl">
<summary><strong>MasterDNS</strong></summary>

صفحه **DNS (MasterDNS)** برای مدیریت DNS، پروفایل‌های MasterDNS و Resolver طراحی شده است.


### قابلیت‌های DNS (MasterDNS)

- تب اختصاصی **DNS**
- مدیریت پروفایل MasterDNS
- مدیریت پروفایل Resolver
- وارد کردن لیست Resolver
- ذخیره پروفایل Resolver
- افزودن پروفایل Resolver
- انتخاب پروفایل Resolver
- حذف پروفایل Resolver
- Refresh Logs
- Clear Logs
- پشتیبانی از SOCKS Bridge
- نمایش وضعیت DNS
- نمایش وضعیت اتصال در هدر
- مدیریت امن‌تر lifecycle سرویس هنگام Stop/Destroy

### حالت‌های MasterDNS

MasterDNS به عنوان یک حالت کمکی برای تست و مدیریت DNS استفاده می‌شود.

کاربردهای معمول:

- تست رفتار Resolver
- مدیریت پروفایل‌های Resolver
- بررسی لاگ‌های DNS
- استفاده از DNS Bridge با مسیر SOCKS محلی
- عیب‌یابی مشکلات مرتبط با DNS

</details>

## عیب‌یابی

- **هیچ کانفیگی پینگ نمی‌دهد** — اشتراک را به‌روز کنید، حافظهٔ موقت پینگ را پاک کنید و دوباره **Ping All** را بزنید.
- **اتصال DNS برقرار نمی‌شود** — پس از تلاش برای اتصال، **Log** را باز کنید. دامنه، نشانی DNS و کلید سرور را با تنظیمات سرور تطبیق دهید.
- **گزارش مشکل** — نسخهٔ برنامه، نسخهٔ اندروید، نام موتور و متن خطا را بنویسید. پیش از انتشار لاگ، رمزها، کلیدهای خصوصی و لینک‌های اشتراک را حذف کنید.

## مجوزها

سیمورغ برای آزمودن مسیرها به اینترنت و وضعیت شبکه، برای هدایت ترافیک به مجوز VPN اندروید و برای حفظ اتصال به سرویس پیش‌زمینه نیاز دارد.

## توسعه و حمایت

توسعه‌دهنده **RKh** · [کانال تلگرام](https://t.me/pingplas_channel) · [حمایت مالی از طریق NOWPayments](https://nowpayments.io/donation/pingplas)

نشانی کیف پول ترون

<div dir="ltr">

`TUnX9wBWzhD2AK9GqB9FJekKaxCvYJNh18`

</div>

هنگام استفاده از سیمورغ، قوانین محل زندگی خود را رعایت کنید.

</div>
