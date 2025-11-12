rm -fv bin/*.apk

mkdir src/net/murat/palavras

java -cp tool ToUnicode net.murat.palavras 100 tool/dictXxYy.txt src/net/murat/palavras/Palavras00.java
java -cp tool ToUnicode net.murat.palavras 100 tool/dictXxYy.txt src/net/murat/palavras/Palavras01.java
java -cp tool ToUnicode net.murat.palavras 100 tool/dictXxYy.txt src/net/murat/palavras/Palavras02.java
java -cp tool ToUnicode net.murat.palavras 100 tool/dictXxYy.txt src/net/murat/palavras/Palavras03.java
java -cp tool ToUnicode net.murat.palavras 100 tool/dictXxYy.txt src/net/murat/palavras/Palavras04.java
java -cp tool ToUnicode net.murat.palavras 100 tool/dictXxYy.txt src/net/murat/palavras/Palavras05.java
java -cp tool ToUnicode net.murat.palavras 100 tool/dictXxYy.txt src/net/murat/palavras/Palavras06.java
java -cp tool ToUnicode net.murat.palavras 100 tool/dictXxYy.txt src/net/murat/palavras/Palavras07.java
java -cp tool ToUnicode net.murat.palavras 100 tool/dictXxYy.txt src/net/murat/palavras/Palavras08.java
java -cp tool ToUnicode net.murat.palavras 100 tool/dictXxYy.txt src/net/murat/palavras/Palavras09.java

javac tool/LogoGen.java -d tool

java -cp tool LogoGen nrw

aapt package -v -f -m -S res -J src -M AndroidManifest.xml -I /usr/java/android/platforms/android-33/android.jar

javac -source 1.8 -target 1.8 -bootclasspath "/usr/java/android/platforms/android-33/android.jar": -sourcepath "src" -cp "/usr/java/android/platforms/android-33/android.jar":"obj" -g:none -proc:none -nowarn -O -Xlint:all -d "obj" "src/net/murat/nrw/Nrw.java"

/usr/java/android/build-tools/29.0.0/dx --dex --verbose --output="bin/classes.dex" "obj"

aapt package -v -f -M "AndroidManifest.xml" -A "assets" -S "res" -I "/usr/java/android/platforms/android-33/android.jar" -F "bin/Nrw.unsigned.apk" "bin"

jarsigner -keystore Nrw.keystore -storepass yourPassw -keypass yourPassw -signedjar "bin/Nrw.signed.apk" "bin/Nrw.unsigned.apk" Nrw.keystore

zipalign -v -f 4 "bin/Nrw.signed.apk" "bin/Nrw.apk"

rm -fv *.keystore.old
rm -fv bin/classes.dex
rm -fv bin/*.signed.*
rm -fv bin/*.unsigned.*
rm -fv src/net/murat/nrw/R.java
rm -rfv obj/*
rm -rfv obj/net

ls bin

echo
echo "Optimal: You can remove mp3 files:
rm -fv assets/voices*.mp3"

