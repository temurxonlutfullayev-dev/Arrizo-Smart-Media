# Arrizo Smart Media — Android Auto audio loyihasi

## Imkoniyatlar
- Android telefon uchun Kotlin ilovasi.
- Media3 MediaLibraryService orqali Android Auto bilan audio kutubxona integratsiyasi.
- Telefonda saqlangan audio fayllarni avtomobilning Android Auto media interfeysida ko‘rsatish.
- Android Auto sozlamalariga tezkor o‘tish.

## Muhim xavfsizlik cheklovi
Android Auto oddiy ilovalarga haydovchi ekranida YouTube videosini ko‘rsatishga ruxsat bermaydi. Ushbu loyiha ushbu cheklovni aylanib o‘tmaydi. Video keyinchalik alohida yo‘lovchi Android displeyi uchun alohida modul sifatida ishlab chiqilishi mumkin.

## Build
GitHub Actions har bir push va workflow dispatch paytida Debug APK yig‘adi. Natija Actions → workflow run → Artifacts bo‘limida `arrizo-smart-media-debug-apk` nomi bilan yuklanadi.

Mahalliy build uchun Android Studio, JDK 17 va Android SDK Platform 35 kerak.
