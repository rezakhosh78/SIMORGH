<div align="center" dir="ltr">

<h1>SIMORGH VPN</h1>

**3.0.0 · Aurora Glass**

![Android 10+](https://img.shields.io/badge/Android-10%2B-176B51) ![ABI arm64-v8a](https://img.shields.io/badge/ABI-arm64--v8a-35445C) ![Xray](https://img.shields.io/badge/Xray-26.12.15-26569C) ![NipoVPN](https://img.shields.io/badge/NipoVPN-3.2.0-6947A5)

[English](README.md) · [فارسی](README_FA.md) · [Telegram](https://t.me/pingplas_channel)

</div>

<div dir="rtl" align="right">
<p dir="rtl"><strong>سیمورغ</strong> یک کلاینت <span dir="ltr">VPN</span> اندروید با ۹ روش اتصال است. برای تست کانفیگ‌های اشتراک از <strong><span dir="ltr">Free V2Ray</span></strong>، برای مقایسهٔ مسیرهای شبکه از <strong><span dir="ltr">MSP</span></strong> و برای اتصال به سرور شخصی از موتور سازگار با پروفایل خود استفاده کنید.</p>
<h2 dir="rtl">شروع سریع</h2>
<p dir="rtl">۱. فایل <span dir="ltr">APK</span> نسخهٔ منتشرشده را روی دستگاه مجهز به پردازندهٔ <span dir="ltr">ARM64</span> با اندروید ۱۰ یا بالاتر نصب کنید.</p>
<p dir="rtl">۲. در بخش <strong><span dir="ltr">Free V2Ray</span></strong> روی <strong><span dir="ltr">Update</span></strong> بزنید. با <strong><span dir="ltr">Ping All</span></strong> کانفیگ‌ها را آزمایش کنید و یکی از موارد پاسخ‌گو را انتخاب کنید.</p>
<p dir="rtl">۳. روی <strong><span dir="ltr">Connect</span></strong> بزنید و درخواست مجوز <span dir="ltr">VPN</span> اندروید را تأیید کنید. پیش از تغییر موتور، اتصال فعلی را قطع کنید.</p>
<blockquote dir="rtl">
<p dir="rtl">اتصال به یک مسیر شبکهٔ فعال نیاز دارد. پینگ موفق به‌تنهایی دسترسی به همهٔ مقصدها را تضمین نمی‌کند.</p>
</blockquote>
<h2 dir="rtl">روش‌های اتصال</h2>
<table dir="rtl">
<thead>
<tr>
<th dir="rtl" align="right">بخش</th>
<th dir="rtl" align="right">گزینه‌های اتصال</th>
</tr>
</thead>
<tbody>
<tr>
<td dir="rtl" align="right">🌐 <span dir="ltr">Core Tunnels</span></td>
<td dir="rtl" align="right"><span dir="ltr">MSP · Free V2Ray · ServerLess</span></td>
</tr>
<tr>
<td dir="rtl" align="right">🛡️ <span dir="ltr">DPI Bypass &amp; Obfuscation</span></td>
<td dir="rtl" align="right"><span dir="ltr">SNI Spoofing · Desync · NipoVPN</span></td>
</tr>
<tr>
<td dir="rtl" align="right">📡 <span dir="ltr">DNS Engines</span></td>
<td dir="rtl" align="right"><span dir="ltr">DNSTT SSH · SoarDNS · MasterDNS</span></td>
</tr>
</tbody>
</table>
<ul dir="rtl">
<li dir="rtl">با دکمهٔ خورشید و ماه در بالای صفحه بین حالت روشن و تاریک جابه‌جا شوید. برنامه انتخابتان را برای اجرای بعدی ذخیره می‌کند.</li>
<li dir="rtl">لینک کانال تلگرام در پایین صفحهٔ اصلی، زیر شمارهٔ نسخه قرار گرفته است.</li>
</ul>
<h2 dir="rtl">🛡️ از <span dir="ltr">Fragment</span> به <span dir="ltr">SNI Spoofing</span></h2>
<p dir="rtl">نام، آدرس و کانفیگ پروفایل‌های قبلی حفظ می‌شوند. تنظیمات قدیمی <span dir="ltr">Fragment</span> کنار گذاشته می‌شوند و برای هر پروفایل می‌توانید دامنهٔ <span dir="ltr">SNI</span>، مقدار <span dir="ltr">TTL</span> و متن کامل <code dir="ltr">dialMode</code> را جداگانه تغییر دهید.</p>
<ul dir="rtl">
<li dir="rtl">بخش <strong><span dir="ltr">Profiles</span></strong> برای افزودن، انتخاب، ویرایش، حذف و تست پینگ پروفایل‌هاست. برای تغییر نام هم از همان فیلد <strong><span dir="ltr">Profile Name</span></strong> استفاده کنید.</li>
<li dir="rtl">بخش <strong><span dir="ltr">Settings</span></strong> امکان انتخاب <span dir="ltr">TTL</span> خودکار یا دستی از ۱ تا ۲۵۵، ویرایش مستقیم <code dir="ltr">dialMode</code> و بازگشت به مقدار پیش‌فرض را فراهم می‌کند.</li>
<li dir="rtl">تست پینگ از مسیر <span dir="ltr">Xray</span> همان پروفایل انجام می‌شود. در صورت شکست، پینگ مستقیم سرور به‌جای نتیجهٔ تونل نمایش داده نمی‌شود.</li>
</ul>
<blockquote dir="rtl">
<p dir="rtl">💡 اگر از نسخهٔ <span dir="ltr">2.0.1</span> ارتقا می‌دهید، پینگ پروفایل‌های قبلی را دوباره بگیرید. این بخش برای اتصال‌های <span dir="ltr">TCP</span> با <span dir="ltr">TLS</span> یا <span dir="ltr">REALITY</span> طراحی شده است.</p>
</blockquote>
<h2 dir="rtl">📡 دو گزینهٔ جدید در <span dir="ltr">DNS Engines</span></h2>
<p dir="rtl">موتور <strong><span dir="ltr">DNSTT SSH</span></strong> از <span dir="ltr">UDP</span>، <span dir="ltr">DoH</span> و <span dir="ltr">DoT</span> برای ارتباط <span dir="ltr">DNS</span> پشتیبانی می‌کند. با زدن <strong><span dir="ltr">Connect</span></strong>، برنامه مقادیر فعلی فرم را ذخیره می‌کند. رمز <span dir="ltr">SSH</span> با <span dir="ltr">Android Keystore</span> رمزگذاری می‌شود.</p>
<blockquote dir="rtl">
<p dir="rtl">🔑 سرور <span dir="ltr">DNSTT</span> باید به <span dir="ltr">SSH</span> متصل باشد. کلید میزبان <span dir="ltr">SSH</span> در اولین اتصال موفق ثبت می‌شود و در اتصال‌های بعدی بررسی خواهد شد. نیازی به وارد کردن دستی اثر انگشت نیست.</p>
</blockquote>
<p dir="rtl">موتور <strong><span dir="ltr">SoarDNS</span></strong> تنظیمات اصلی دامنه، کلید عمومی سرور و فهرست سرورهای <span dir="ltr">DNS</span> را از <strong><span dir="ltr">Advance Settings</span></strong> جدا می‌کند. این بخش ۱۱ گزینه دارد که شامل چهار حالت <span dir="ltr">TCP</span>، اندازهٔ درخواست و پاسخ، تعداد درخواست‌ها و جریان‌های هم‌زمان، بافرها و زمان انتظار است. با <strong><span dir="ltr">Reset to defaults</span></strong> می‌توانید مقادیر پیش‌فرض را برگردانید.</p>
<p dir="rtl">در هر دو صفحه، <strong><span dir="ltr">Log</span></strong> مستقل از تنظیمات باز می‌شود. دکمهٔ اتصال هنگام شروع <strong><span dir="ltr">Cancel</span></strong> و پس از اتصال <strong><span dir="ltr">Disconnect</span></strong> را نشان می‌دهد. برنامه وضعیت را مستقیماً از سرویس <span dir="ltr">VPN</span> می‌گیرد تا پس از قطع ناگهانی، دکمه در وضعیت قبلی نماند.</p>
<h2 dir="rtl">⚙️ هسته‌ها و سازگاری کانفیگ‌ها</h2>
<ul dir="rtl">
<li dir="rtl">هستهٔ <strong><span dir="ltr">Xray</span></strong> از نسخهٔ <code dir="ltr">26.6.27</code> به <code dir="ltr">26.12.15</code> ارتقا یافت. پینگ و اتصال <span dir="ltr">Free V2Ray</span> اکنون تنظیمات قدیمی <span dir="ltr">VLESS</span>، <span dir="ltr">VMess</span>، <span dir="ltr">Trojan</span>، <span dir="ltr">Shadowsocks</span>، <span dir="ltr">SOCKS</span> و <span dir="ltr">HTTP</span> را به قالب جدید هسته تبدیل می‌کنند.</li>
<li dir="rtl">حالت <strong><span dir="ltr">ServerLess</span></strong> اکنون دستهٔ <code dir="ltr">CATEGORY-AI-RU</code> را در <span dir="ltr">GeoSite</span> دارد. نبود این دسته باعث می‌شد بعضی کانفیگ‌ها پیش از باز شدن پورت محلی متوقف شوند.</li>
<li dir="rtl">هستهٔ <strong><span dir="ltr">NipoVPN</span></strong> به نسخهٔ <code dir="ltr">3.2.0</code> ارتقا یافت. گزینهٔ <span dir="ltr">AES</span> به پروفایل‌ها اضافه شد و ساختار <span dir="ltr">YAML</span> به‌روز شد. مقدار <span dir="ltr">AES</span> را با تنظیمات سرور هماهنگ کنید.</li>
</ul>
<h2 dir="rtl">راهنمای پروفایل‌ها</h2>
<p dir="rtl">حالت <strong><span dir="ltr">ServerLess</span></strong> از کانفیگ داخلی برنامه استفاده می‌کند. گزینهٔ <strong><span dir="ltr">Desync</span></strong> در گروه <strong><span dir="ltr">DPI Bypass &amp; Obfuscation</span></strong> قرار دارد. برای <strong><span dir="ltr">NipoVPN</span></strong> لینک <code dir="ltr">nipovpn://</code> را وارد کنید و پیش از اتصال، آدرس سرور، پورت و گزینهٔ <span dir="ltr">AES</span> را بررسی کنید.</p>
<details dir="rtl">
<summary dir="rtl"><strong><span dir="ltr">MSP</span></strong></summary>
<p dir="rtl">صفحه <strong><span dir="ltr">MSP</span></strong> بخش اصلی برای شرایط خاص شبکه ایران است.</p>
<p dir="rtl">این بخش برای زمانی طراحی شده که اینترنت بین‌الملل مسدود، شدیداً محدود یا ناپایدار است اما اینترانت ملی، شبکه داخلی یا مسیرهای داخلی هنوز در دسترس هستند. در این حالت <span dir="ltr">MSP</span> با موتور <strong><span dir="ltr">RKh-MSP</span></strong>، اسکن <span dir="ltr">IP</span>، انتخاب <span dir="ltr">SNI</span> و ساخت مسیر تلاش می‌کند راهی برای دسترسی ایجاد کند.</p>
<blockquote dir="rtl">
<p dir="rtl">✅ <strong><span dir="ltr">MSP</span> برای شرایط اینترانت ملی ایران، قطعی کامل اینترنت بین‌الملل و محدودیت شدید اینترنت مناسب است، به شرطی که شبکه داخلی یا مسیر مورد نیاز هنوز در دسترس باشد.</strong></p>
</blockquote>
<h3 dir="rtl">قابلیت‌های <span dir="ltr">MSP</span></h3>
<ul dir="rtl">
<li dir="rtl">موتور <strong><span dir="ltr">RKh-MSP</span></strong></li>
<li dir="rtl">انتخاب <span dir="ltr">ISP</span></li>
<li dir="rtl">انتخاب <span dir="ltr">SNI</span></li>
<li dir="rtl">اسکن <span dir="ltr">IP</span> روی پورت <span dir="ltr">443</span></li>
<li dir="rtl">پشتیبانی از <span dir="ltr">IP</span> دستی</li>
<li dir="rtl">انتخاب سرعت اسکن</li>
<li dir="rtl">انتخاب حداکثر تعداد <span dir="ltr">IP</span></li>
<li dir="rtl">حالت <span dir="ltr">Proxy</span></li>
<li dir="rtl">حالت <span dir="ltr">VPN</span></li>
<li dir="rtl">پراکسی داخلی <span dir="ltr">SOCKS5</span></li>
<li dir="rtl">پراکسی داخلی <span dir="ltr">HTTP</span></li>
<li dir="rtl"><span dir="ltr">Next IP</span></li>
<li dir="rtl"><span dir="ltr">Ping All</span> برای آدرس‌های سالم</li>
<li dir="rtl"><span dir="ltr">Routing Strategy</span></li>
<li dir="rtl"><span dir="ltr">CF Config</span> برای <span dir="ltr">VLESS</span></li>
<li dir="rtl">نمایش مسیر فعال</li>
<li dir="rtl">شمارنده‌های <span dir="ltr">Scanned / Clean / Saved</span></li>
<li dir="rtl">نمایش زنده سرعت</li>
<li dir="rtl">اسکن پس‌زمینه</li>
<li dir="rtl">خروج خود <span dir="ltr">SIMORGH</span> از تونل <span dir="ltr">VPN</span> برای اسکن دقیق‌تر</li>
</ul>
<h3 dir="rtl">حالت پراکسی در <span dir="ltr">MSP</span></h3>
<p dir="rtl">در <strong><span dir="ltr">Proxy Mode</span></strong> برنامه فقط پراکسی محلی را اجرا می‌کند.</p>
<p dir="rtl">پورت‌ها:</p>
<div dir="ltr" align="left">
<pre class="text"><code>SOCKS5: 127.0.0.1:9990
HTTP:   127.0.0.1:9991</code></pre>
</div>
<p dir="rtl">کاربردهای حالت پراکسی:</p>
<ul dir="rtl">
<li dir="rtl">استفاده از <span dir="ltr">SIMORGH</span> با برنامه‌هایی مثل <span dir="ltr">v2rayNG</span></li>
<li dir="rtl">تست مسیر <span dir="ltr">RKh-MSP</span> بدون اجرای <span dir="ltr">VPN</span> کامل اندروید</li>
<li dir="rtl">دیباگ</li>
<li dir="rtl">زمانی که فقط پراکسی محلی لازم است</li>
</ul>
<h3 dir="rtl">حالت وی‌پی‌ان در <span dir="ltr">MSP</span></h3>
<p dir="rtl">در <strong><span dir="ltr">VPN Mode</span></strong> تمام ترافیک اندروید از <span dir="ltr">SIMORGH</span> عبور می‌کند.</p>
<p dir="rtl">جریان کلی:</p>
<div dir="ltr" align="left">
<pre class="text"><code>Android TUN
   ↓
tun2socks
   ↓
Xray
   ↓
Local RKh-MSP Proxy
   ↓
Clean IP Pool</code></pre>
</div>
<p dir="rtl">کاربردهای حالت وی‌پی‌ان:</p>
<ul dir="rtl">
<li dir="rtl">تونل کامل دستگاه</li>
<li dir="rtl">اتصال مستقیم از داخل <span dir="ltr">SIMORGH</span></li>
<li dir="rtl">استفاده از آدرس‌های سالم پیدا شده</li>
<li dir="rtl">استفاده ساده‌تر نسبت به <span dir="ltr">Proxy Mode</span></li>
</ul>
<h3 dir="rtl">تنظیمات <span dir="ltr">MSP</span></h3>
<p dir="rtl">تنظیمات از آیکن <span dir="ltr">Settings</span> در دسترس هستند.</p>
<h4 dir="rtl"><span dir="ltr">ISP</span></h4>
<p dir="rtl">انتخاب <span dir="ltr">ISP</span> برای اسکن <span dir="ltr">IP.</span></p>
<p dir="rtl">پیش‌فرض:</p>
<div dir="ltr" align="left">
<pre class="text"><code>AbrArvan CDN and IaaS</code></pre>
</div>
<h4 dir="rtl"><span dir="ltr">SNI</span></h4>
<p dir="rtl">انتخاب مقدارهای <span dir="ltr">SNI</span> برای تست <span dir="ltr">TLS.</span></p>
<p dir="rtl">پیش‌فرض:</p>
<div dir="ltr" align="left">
<pre class="text"><code>chatgpt.com</code></pre>
</div>
<h4 dir="rtl"><span dir="ltr">Manual IP</span></h4>
<p dir="rtl">می‌توانید <span dir="ltr">IP</span>، <span dir="ltr">CIDR</span> یا بازه <span dir="ltr">IP</span> را به صورت دستی وارد کنید.</p>
<p dir="rtl">وقتی <span dir="ltr">Manual IP</span> فعال باشد:</p>
<ul dir="rtl">
<li dir="rtl">اسکن رنج <span dir="ltr">ISP</span> رد می‌شود</li>
<li dir="rtl">آدرس‌های دستی توسط برنامه تست می‌شوند</li>
<li dir="rtl">فقط آدرس‌های واردشده بررسی می‌شوند</li>
</ul>
<h4 dir="rtl"><span dir="ltr">Scan</span></h4>
<p dir="rtl">گزینه‌های اسکن:</p>
<ul dir="rtl">
<li dir="rtl"><span dir="ltr">Slow</span></li>
<li dir="rtl"><span dir="ltr">Normal</span></li>
<li dir="rtl"><span dir="ltr">Fast</span></li>
<li dir="rtl"><span dir="ltr">Max IPs</span></li>
</ul>
<p dir="rtl">حداکثر پیش‌فرض:</p>
<div dir="ltr" align="left">
<pre class="text"><code>33000</code></pre>
</div>
<h4 dir="rtl"><span dir="ltr">Proxy</span></h4>
<p dir="rtl">انتخاب پروتکل پراکسی محلی:</p>
<ul dir="rtl">
<li dir="rtl"><span dir="ltr">SOCKS5</span></li>
<li dir="rtl"><span dir="ltr">HTTP</span></li>
</ul>
<h4 dir="rtl"><span dir="ltr">Route</span></h4>
<p dir="rtl">استراتژی‌های <span dir="ltr">Route</span>:</p>
<table dir="rtl">
<thead>
<tr>
<th dir="rtl" align="right">گزینه</th>
<th dir="rtl" align="right">توضیح</th>
</tr>
</thead>
<tbody>
<tr>
<td dir="rtl" align="right"><span dir="ltr">Default</span></td>
<td dir="rtl" align="right">آدرس‌های سالم/ذخیره‌شده را برای هاست مقصد تست می‌کند و مسیر کارکرده را نگه می‌دارد</td>
</tr>
<tr>
<td dir="rtl" align="right"><span dir="ltr">Random</span></td>
<td dir="rtl" align="right">انتخاب تصادفی از آدرس‌های سالم</td>
</tr>
<tr>
<td dir="rtl" align="right"><span dir="ltr">Round Robin</span></td>
<td dir="rtl" align="right">چرخش بین آدرس‌های سالم</td>
</tr>
<tr>
<td dir="rtl" align="right"><span dir="ltr">Least Loss</span></td>
<td dir="rtl" align="right">انتخاب مسیر با خطای کمتر</td>
</tr>
<tr>
<td dir="rtl" align="right"><span dir="ltr">Lowest Latency</span></td>
<td dir="rtl" align="right">انتخاب مسیر با کمترین تأخیر</td>
</tr>
<tr>
<td dir="rtl" align="right"><span dir="ltr">Hybrid Score</span></td>
<td dir="rtl" align="right">ترکیب کیفیت، تأخیر و خطا برای انتخاب بهتر</td>
</tr>
</tbody>
</table>
</details>
<details dir="rtl">
<summary dir="rtl"><strong><span dir="ltr">CF Config</span></strong></summary>
<p dir="rtl"><strong><span dir="ltr">CF Config</span></strong> داخل صفحه <span dir="ltr">MSP</span> قرار دارد.</p>
<p dir="rtl">این بخش برای کانفیگ‌های <span dir="ltr">Cloudflare VLESS WS TLS</span> طراحی شده است.</p>
<p dir="rtl">عنوان نمایشی:</p>
<div dir="ltr" align="left">
<pre class="text"><code>CF Config
Cloudflare VLESS WS TLS Config</code></pre>
</div>
<h3 dir="rtl">قابلیت‌های <span dir="ltr">CF Config</span></h3>
<ul dir="rtl">
<li dir="rtl">فعال/غیرفعال کردن <span dir="ltr">CF Config</span></li>
<li dir="rtl">وارد کردن کانفیگ <span dir="ltr">VLESS</span></li>
<li dir="rtl">استفاده از آدرس‌های سالم حاصل از اسکن <span dir="ltr">MSP</span></li>
<li dir="rtl">تست تأخیر برای آدرس‌ها</li>
<li dir="rtl">دکمه <strong><span dir="ltr">Latency All</span></strong></li>
<li dir="rtl">دکمه <strong><span dir="ltr">Connect</span></strong></li>
<li dir="rtl">مرتب‌سازی بر اساس تأخیر</li>
<li dir="rtl">جایگزینی فقط <span dir="ltr">address</span> کانفیگ <span dir="ltr">VLESS</span> با <span dir="ltr">IP</span> انتخاب‌شده</li>
</ul>
<blockquote dir="rtl">
<p dir="rtl">در <span dir="ltr">CF Config</span> فقط <span dir="ltr">address</span> کانفیگ <span dir="ltr">VLESS</span> با <span dir="ltr">IP</span> سالم جایگزین می‌شود. <span dir="ltr">SNI</span>، <span dir="ltr">Host</span> و <span dir="ltr">Path</span> از کانفیگ اصلی باقی می‌مانند.</p>
</blockquote>
</details>
<details dir="rtl">
<summary dir="rtl"><strong><span dir="ltr">NipoVPN</span></strong></summary>
<p dir="rtl">صفحه <strong><span dir="ltr">NipoVPN</span></strong> از پروفایل‌های <code dir="ltr">nipovpn://</code> و اتصال <span dir="ltr">Native NipoVPN</span> پشتیبانی می‌کند.</p>
<p dir="rtl">هسته <span dir="ltr">NipoVPN</span> داخل برنامه قرار دارد و کانفیگ پیش‌فرض آن داخل <span dir="ltr">SIMORGH</span> مدیریت می‌شود.</p>
<h3 dir="rtl">جریان ترافیک <span dir="ltr">NipoVPN</span></h3>
<div dir="ltr" align="left">
<pre class="text"><code>Android VPN TUN
   ↓
tun2socks
   ↓
Xray local SOCKS inbound
   ↓
Xray SOCKS outbound
   ↓
NipoVPN SOCKS5 Agent</code></pre>
</div>
<p dir="rtl">پورت داخلی <span dir="ltr">NipoVPN</span>:</p>
<div dir="ltr" align="left">
<pre class="text"><code>127.0.0.1:9992</code></pre>
</div>
<p dir="rtl">نمایش در <span dir="ltr">UI</span>:</p>
<div dir="ltr" align="left">
<pre class="text"><code>SOCKS5 9992 → XRAY</code></pre>
</div>
<h3 dir="rtl">قابلیت‌های <span dir="ltr">NipoVPN</span></h3>
<ul dir="rtl">
<li dir="rtl">تب اختصاصی <strong><span dir="ltr">NipoVPN</span></strong></li>
<li dir="rtl">اتصال <span dir="ltr">NipoVPN Agent</span></li>
<li dir="rtl">وارد کردن لینک <code dir="ltr">nipovpn://</code></li>
<li dir="rtl">دکمه <strong><span dir="ltr">Add Profile</span></strong></li>
<li dir="rtl">لیست پروفایل‌ها</li>
<li dir="rtl">انتخاب پروفایل</li>
<li dir="rtl">ویرایش پروفایل با آیکن مداد</li>
<li dir="rtl">خروجی/کپی پروفایل با آیکن کپی</li>
<li dir="rtl">حذف پروفایل</li>
<li dir="rtl">ذخیره پروفایل</li>
<li dir="rtl">تست سرور <span dir="ltr">NipoVPN</span></li>
<li dir="rtl"><span dir="ltr">Reset</span> کانفیگ</li>
<li dir="rtl">نمایش <span dir="ltr">Ping</span></li>
<li dir="rtl">نمایش <span dir="ltr">Nipo Server</span></li>
<li dir="rtl">نمایش <span dir="ltr">SOCKS5</span> محلی</li>
<li dir="rtl">وضعیت <code dir="ltr">NipoVPN connected</code></li>
<li dir="rtl"><span dir="ltr">Google DNS</span></li>
<li dir="rtl">خروج خود برنامه از <span dir="ltr">loop</span> تونل <span dir="ltr">VPN</span></li>
</ul>
<h3 dir="rtl">فیلدهای قابل ویرایش <span dir="ltr">NipoVPN</span></h3>
<p dir="rtl">بعد از وارد کردن پروفایل، این فیلدها قابل ویرایش هستند:</p>
<ul dir="rtl">
<li dir="rtl"><span dir="ltr">Name</span></li>
<li dir="rtl"><span dir="ltr">Token</span></li>
<li dir="rtl"><span dir="ltr">Protocol</span></li>
<li dir="rtl"><span dir="ltr">Fake URLs</span></li>
<li dir="rtl"><span dir="ltr">Methods</span></li>
<li dir="rtl"><span dir="ltr">Endpoints</span></li>
<li dir="rtl"><span dir="ltr">Timeout</span></li>
<li dir="rtl"><span dir="ltr">Pull Timeout</span></li>
<li dir="rtl"><span dir="ltr">Tunnel Enable</span></li>
<li dir="rtl"><span dir="ltr">Connection Reuse</span></li>
<li dir="rtl"><span dir="ltr">TLS Enable</span></li>
<li dir="rtl"><span dir="ltr">TLS Verify Peer</span></li>
<li dir="rtl"><span dir="ltr">TLS Cert File</span></li>
<li dir="rtl"><span dir="ltr">TLS Key File</span></li>
<li dir="rtl"><span dir="ltr">TLS CA File</span></li>
<li dir="rtl"><span dir="ltr">Log Level</span></li>
<li dir="rtl"><span dir="ltr">Server IP</span></li>
<li dir="rtl"><span dir="ltr">Server Port</span></li>
<li dir="rtl"><span dir="ltr">HTTP Version</span></li>
<li dir="rtl"><span dir="ltr">User Agent</span></li>
</ul>
</details>
<details dir="rtl">
<summary dir="rtl"><strong><span dir="ltr">MasterDNS</span></strong></summary>
<p dir="rtl">صفحه <strong><span dir="ltr">MasterDNS</span></strong> برای مدیریت <span dir="ltr">DNS</span>، پروفایل‌های <span dir="ltr">MasterDNS</span> و <span dir="ltr">Resolver</span> طراحی شده است.</p>
<h3 dir="rtl">قابلیت‌های <span dir="ltr">MasterDNS</span></h3>
<ul dir="rtl">
<li dir="rtl">تب اختصاصی <strong><span dir="ltr">DNS</span></strong></li>
<li dir="rtl">مدیریت پروفایل <span dir="ltr">MasterDNS</span></li>
<li dir="rtl">مدیریت پروفایل <span dir="ltr">Resolver</span></li>
<li dir="rtl">وارد کردن لیست <span dir="ltr">Resolver</span></li>
<li dir="rtl">ذخیره پروفایل <span dir="ltr">Resolver</span></li>
<li dir="rtl">افزودن پروفایل <span dir="ltr">Resolver</span></li>
<li dir="rtl">انتخاب پروفایل <span dir="ltr">Resolver</span></li>
<li dir="rtl">حذف پروفایل <span dir="ltr">Resolver</span></li>
<li dir="rtl"><span dir="ltr">Refresh Logs</span></li>
<li dir="rtl"><span dir="ltr">Clear Logs</span></li>
<li dir="rtl">پشتیبانی از <span dir="ltr">SOCKS Bridge</span></li>
<li dir="rtl">نمایش وضعیت <span dir="ltr">DNS</span></li>
<li dir="rtl">نمایش وضعیت اتصال در هدر</li>
<li dir="rtl">مدیریت امن‌تر <span dir="ltr">lifecycle</span> سرویس هنگام <span dir="ltr">Stop/Destroy</span></li>
</ul>
<h3 dir="rtl">حالت‌های <span dir="ltr">MasterDNS</span></h3>
<p dir="rtl"><span dir="ltr">MasterDNS</span> به عنوان یک حالت کمکی برای تست و مدیریت <span dir="ltr">DNS</span> استفاده می‌شود.</p>
<p dir="rtl">کاربردهای معمول:</p>
<ul dir="rtl">
<li dir="rtl">تست رفتار <span dir="ltr">Resolver</span></li>
<li dir="rtl">مدیریت پروفایل‌های <span dir="ltr">Resolver</span></li>
<li dir="rtl">بررسی لاگ‌های <span dir="ltr">DNS</span></li>
<li dir="rtl">استفاده از <span dir="ltr">DNS Bridge</span> با مسیر <span dir="ltr">SOCKS</span> محلی</li>
<li dir="rtl">عیب‌یابی مشکلات مرتبط با <span dir="ltr">DNS</span></li>
</ul>
</details>
<h2 dir="rtl">عیب‌یابی</h2>
<ul dir="rtl">
<li dir="rtl"><strong>هیچ کانفیگی پینگ نمی‌دهد</strong> — اشتراک را به‌روز کنید، حافظهٔ موقت پینگ را پاک کنید و دوباره <strong><span dir="ltr">Ping All</span></strong> را بزنید.</li>
<li dir="rtl"><strong>اتصال <span dir="ltr">DNS</span> برقرار نمی‌شود</strong> — پس از تلاش برای اتصال، <strong><span dir="ltr">Log</span></strong> را باز کنید. دامنه، نشانی <span dir="ltr">DNS</span> و کلید سرور را با تنظیمات سرور تطبیق دهید.</li>
<li dir="rtl"><strong>گزارش مشکل</strong> — نسخهٔ برنامه، نسخهٔ اندروید، نام موتور و متن خطا را بنویسید. پیش از انتشار لاگ، رمزها، کلیدهای خصوصی و لینک‌های اشتراک را حذف کنید.</li>
</ul>
<h2 dir="rtl">مجوزها</h2>
<p dir="rtl">سیمورغ برای آزمودن مسیرها به اینترنت و وضعیت شبکه، برای هدایت ترافیک به مجوز <span dir="ltr">VPN</span> اندروید و برای حفظ اتصال به سرویس پیش‌زمینه نیاز دارد.</p>
<h2 dir="rtl">توسعه و حمایت</h2>
<p dir="rtl">توسعه‌دهنده <strong><span dir="ltr">RKh</span></strong> · <a href="https://t.me/pingplas_channel">کانال تلگرام</a> · <a href="https://nowpayments.io/donation/pingplas">حمایت مالی از طریق <span dir="ltr">NOWPayments</span></a></p>
<p dir="rtl">نشانی کیف پول ترون</p>
<div dir="ltr">
<p><code>TUnX9wBWzhD2AK9GqB9FJekKaxCvYJNh18</code></p>
</div>
<p dir="rtl">هنگام استفاده از سیمورغ، قوانین محل زندگی خود را رعایت کنید.</p>
</div>
