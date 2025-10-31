package df;

import af.f0;
import android.util.Log;
import androidx.annotation.NonNull;
import com.facebook.stetho.common.Utf8Charset;
import ff.f;
import ff.h;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import xe.j;
import xe.k;

/* compiled from: CrashlyticsReportPersistence.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final Charset f11940e = Charset.forName(Utf8Charset.NAME);

    /* renamed from: f, reason: collision with root package name */
    public static final int f11941f = 15;

    /* renamed from: g, reason: collision with root package name */
    public static final bf.a f11942g = new bf.a();
    public static final w2.d h = new w2.d(4);

    /* renamed from: i, reason: collision with root package name */
    public static final k f11943i = new k(1);

    /* renamed from: a, reason: collision with root package name */
    public final AtomicInteger f11944a = new AtomicInteger(0);

    /* renamed from: b, reason: collision with root package name */
    public final d f11945b;

    /* renamed from: c, reason: collision with root package name */
    public final h f11946c;

    /* renamed from: d, reason: collision with root package name */
    public final j f11947d;

    public b(d dVar, f fVar, j jVar) {
        this.f11945b = dVar;
        this.f11946c = fVar;
        this.f11947d = jVar;
    }

    public static void a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    @NonNull
    public static String d(@NonNull File file) {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int read = fileInputStream.read(bArr);
                if (read > 0) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    String str = new String(byteArrayOutputStream.toByteArray(), f11940e);
                    fileInputStream.close();
                    return str;
                }
            } catch (Throwable th2) {
                try {
                    fileInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    public static void e(File file, String str) {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f11940e);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th2) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList();
        d dVar = this.f11945b;
        arrayList.addAll(d.e(dVar.f11954f.listFiles()));
        arrayList.addAll(d.e(dVar.f11955g.listFiles()));
        w2.d dVar2 = h;
        Collections.sort(arrayList, dVar2);
        List e10 = d.e(dVar.f11953e.listFiles());
        Collections.sort(e10, dVar2);
        arrayList.addAll(e10);
        return arrayList;
    }

    public final void c(@NonNull f0.e.d dVar, @NonNull String str, boolean z10) {
        String str2;
        d dVar2 = this.f11945b;
        int i10 = ((f) this.f11946c).b().f13803a.f13812a;
        f11942g.getClass();
        String a10 = bf.a.f6728a.a(dVar);
        String format = String.format(Locale.US, "%010d", Integer.valueOf(this.f11944a.getAndIncrement()));
        if (z10) {
            str2 = "_";
        } else {
            str2 = "";
        }
        try {
            e(dVar2.b(str, a0.f.i("event", format, str2)), a10);
        } catch (IOException e10) {
            Log.w("FirebaseCrashlytics", "Could not persist event for session " + str, e10);
        }
        FilenameFilter filenameFilter = new FilenameFilter() { // from class: df.a
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str3) {
                if (str3.startsWith("event") && !str3.endsWith("_")) {
                    return true;
                }
                return false;
            }
        };
        dVar2.getClass();
        File file = new File(dVar2.f11952d, str);
        file.mkdirs();
        List<File> e11 = d.e(file.listFiles(filenameFilter));
        Collections.sort(e11, new k2.a(4));
        int size = e11.size();
        for (File file2 : e11) {
            if (size > i10) {
                d.d(file2);
                size--;
            } else {
                return;
            }
        }
    }
}
