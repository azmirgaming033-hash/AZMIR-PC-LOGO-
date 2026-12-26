AZMIR PC LOGO - GitHub Actions project

গুরুত্বপূর্ণ:
1. এই ZIP-এর সব ফাইল ও ফোল্ডার একসাথে Extract করবে।
2. Extract করার পর AZMIR-PC-LOGO-COMPLETE ফোল্ডারের ভেতরের সবকিছু (app, .github,
   settings.gradle.kts, build.gradle.kts, gradle.properties) GitHub repository-র
   মূল জায়গায় Upload করবে। বাইরের AZMIR-PC-LOGO-COMPLETE ফোল্ডারটি নিজে Upload করবে না।
3. GitHub Actions-এ "Build AZMIR PC LOGO APK" workflow চালাবে।
4. সফল হলে Actions run-এর Artifacts থেকে AZMIR-PC-LOGO-APK ডাউনলোড করবে।

Login key: AE1122

নোট:
- এই প্রজেক্টটি এখানে Android SDK দিয়ে build/test করা হয়নি; GitHub Actions-এ build হবে কি না
  তা workflow run-ই নিশ্চিত করবে।
- Login key অ্যাপের কোডে রাখা demo key; এটি secure server authentication নয়।
- Floating PC logo শুধু স্ক্রিনে overlay হিসেবে দেখা যায়। এটি Free Fire-এর official PC badge
  বা player profile পরিবর্তন করে না।
- Root permission বাধ্যতামূলক নয়; app চালাতে root করা দরকার নেই।
