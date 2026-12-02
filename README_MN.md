# PO DUAL ENGINE — Android WebView test project

Энэ бол APK-ийн **туршилтын эх код**. Pocket Option-ийг аппын 1-р табын Android WebView-д, V4.0 анализаторыг 2-р табт local HTML asset-аар нээнэ.

## Чухал хязгаарлалт
- Pocket Option өөрөө WebView орчныг хориглож болох тул нэвтрэх/арилжааны дэлгэц нээгдэх баталгаа байхгүй. `refused to connect`, хоосон дэлгэц эсвэл нэвтрэх алдаа гарвал платформын хязгаарлалт байж болно.
- Энэ апп хамгаалалтыг тойрохгүй, сертификатын алдааг зөвшөөрөхгүй.
- Pocket Option-ийн бодит үнэ, графикийг анализатор руу автоматаар дамжуулахгүй.
- Автомат арилжааны захиалга илгээхгүй. Анализаторын зураг оруулах болон OHLC хэсгийг гараар ашиглана.
- Энэ төсөл APK болж хараахан build/test хийгдээгүй. GitHub Actions-аар debug APK гаргах тохиргоо хавсаргасан.

## Утсаар APK гаргах ерөнхий алхам
1. ZIP-ийг задлахгүйгээр GitHub-д шинэ repository үүсгээд файлуудыг upload хийх, эсвэл ZIP-ийг компьютерээс upload хийх шаардлагатай. GitHub mobile app/browser-ийн интерфейс өөр байж болно.
2. Repository-ийн **Actions** таб руу ор.
3. **Build Android APK** workflow-г сонгоод **Run workflow** дар.
4. Ажил дуусмагц workflow run доторх **Artifacts** хэсгээс `PO-Dual-Engine-debug-apk` тат.
5. APK-г утсан дээр суулгахдаа Android-ийн зөвшөөрлийг зөвхөн итгэж буй өөрийн build-д өг.

## Техникийн мэдээлэл
- Android Gradle Plugin 8.7.3, Gradle 8.9, JDK 17.
- minSdk 23, compileSdk 35.
- WebView JavaScript, DOM storage, cookies, image file picker идэвхтэй.
