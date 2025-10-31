package df;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import ue.f;
import xe.g;

/* compiled from: FileStore.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f11949a;

    /* renamed from: b, reason: collision with root package name */
    public final File f11950b;

    /* renamed from: c, reason: collision with root package name */
    public final File f11951c;

    /* renamed from: d, reason: collision with root package name */
    public final File f11952d;

    /* renamed from: e, reason: collision with root package name */
    public final File f11953e;

    /* renamed from: f, reason: collision with root package name */
    public final File f11954f;

    /* renamed from: g, reason: collision with root package name */
    public final File f11955g;

    public d(Context context) {
        String str;
        String replaceAll;
        String c10 = f.f32503a.c(context).c();
        this.f11949a = c10;
        File filesDir = context.getFilesDir();
        this.f11950b = filesDir;
        if (!c10.isEmpty()) {
            StringBuilder sb2 = new StringBuilder(".crashlytics.v3");
            sb2.append(File.separator);
            if (c10.length() > 40) {
                replaceAll = g.i(c10);
            } else {
                replaceAll = c10.replaceAll("[^a-zA-Z0-9.]", "_");
            }
            sb2.append(replaceAll);
            str = sb2.toString();
        } else {
            str = ".com.google.firebase.crashlytics.files.v1";
        }
        File file = new File(filesDir, str);
        c(file);
        this.f11951c = file;
        File file2 = new File(file, "open-sessions");
        c(file2);
        this.f11952d = file2;
        File file3 = new File(file, "reports");
        c(file3);
        this.f11953e = file3;
        File file4 = new File(file, "priority-reports");
        c(file4);
        this.f11954f = file4;
        File file5 = new File(file, "native-reports");
        c(file5);
        this.f11955g = file5;
    }

    public static synchronized void c(File file) {
        synchronized (d.class) {
            if (file.exists()) {
                if (file.isDirectory()) {
                    return;
                }
                String str = "Unexpected non-directory file: " + file + "; deleting file and creating new directory.";
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", str, null);
                }
                file.delete();
            }
            if (!file.mkdirs()) {
                Log.e("FirebaseCrashlytics", "Could not create Crashlytics-specific directory: " + file, null);
            }
        }
    }

    public static boolean d(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                d(file2);
            }
        }
        return file.delete();
    }

    public static <T> List<T> e(T[] tArr) {
        if (tArr == null) {
            return Collections.emptyList();
        }
        return Arrays.asList(tArr);
    }

    public final void a(String str) {
        boolean z10;
        File file = new File(this.f11950b, str);
        if (file.exists() && d(file)) {
            String str2 = "Deleted previous Crashlytics file system: " + file.getPath();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                Log.d("FirebaseCrashlytics", str2, null);
            }
        }
    }

    public final File b(String str, String str2) {
        File file = new File(this.f11952d, str);
        file.mkdirs();
        return new File(file, str2);
    }
}
