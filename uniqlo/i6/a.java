package i6;

import android.os.StrictMode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: DiskLruCache.java */
/* loaded from: classes.dex */
public final class a implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final File f16902a;

    /* renamed from: b, reason: collision with root package name */
    public final File f16903b;

    /* renamed from: c, reason: collision with root package name */
    public final File f16904c;

    /* renamed from: d, reason: collision with root package name */
    public final File f16905d;

    /* renamed from: f, reason: collision with root package name */
    public final long f16907f;

    /* renamed from: q, reason: collision with root package name */
    public BufferedWriter f16910q;

    /* renamed from: s, reason: collision with root package name */
    public int f16912s;

    /* renamed from: p, reason: collision with root package name */
    public long f16909p = 0;

    /* renamed from: r, reason: collision with root package name */
    public final LinkedHashMap<String, d> f16911r = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: t, reason: collision with root package name */
    public long f16913t = 0;
    public final ThreadPoolExecutor u = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b());

    /* renamed from: v, reason: collision with root package name */
    public final CallableC0233a f16914v = new CallableC0233a();

    /* renamed from: e, reason: collision with root package name */
    public final int f16906e = 1;

    /* renamed from: i, reason: collision with root package name */
    public final int f16908i = 1;

    /* compiled from: DiskLruCache.java */
    /* renamed from: i6.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class CallableC0233a implements Callable<Void> {
        public CallableC0233a() {
        }

        @Override // java.util.concurrent.Callable
        public final Void call() {
            synchronized (a.this) {
                a aVar = a.this;
                if (aVar.f16910q != null) {
                    aVar.y0();
                    if (a.this.h0()) {
                        a.this.t0();
                        a.this.f16912s = 0;
                    }
                    return null;
                }
                return null;
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: classes.dex */
    public static final class b implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public final synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: classes.dex */
    public final class c {

        /* renamed from: a, reason: collision with root package name */
        public final d f16916a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean[] f16917b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f16918c;

        public c(d dVar) {
            boolean[] zArr;
            this.f16916a = dVar;
            if (dVar.f16924e) {
                zArr = null;
            } else {
                zArr = new boolean[a.this.f16908i];
            }
            this.f16917b = zArr;
        }

        public final void a() {
            a.a(a.this, this, false);
        }

        public final File b() {
            File file;
            synchronized (a.this) {
                d dVar = this.f16916a;
                if (dVar.f16925f == this) {
                    if (!dVar.f16924e) {
                        this.f16917b[0] = true;
                    }
                    file = dVar.f16923d[0];
                    if (!a.this.f16902a.exists()) {
                        a.this.f16902a.mkdirs();
                    }
                } else {
                    throw new IllegalStateException();
                }
            }
            return file;
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: classes.dex */
    public final class d {

        /* renamed from: a, reason: collision with root package name */
        public final String f16920a;

        /* renamed from: b, reason: collision with root package name */
        public final long[] f16921b;

        /* renamed from: c, reason: collision with root package name */
        public final File[] f16922c;

        /* renamed from: d, reason: collision with root package name */
        public final File[] f16923d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f16924e;

        /* renamed from: f, reason: collision with root package name */
        public c f16925f;

        public d(String str) {
            this.f16920a = str;
            int i10 = a.this.f16908i;
            this.f16921b = new long[i10];
            this.f16922c = new File[i10];
            this.f16923d = new File[i10];
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            for (int i11 = 0; i11 < a.this.f16908i; i11++) {
                sb2.append(i11);
                File[] fileArr = this.f16922c;
                String sb3 = sb2.toString();
                File file = a.this.f16902a;
                fileArr[i11] = new File(file, sb3);
                sb2.append(".tmp");
                this.f16923d[i11] = new File(file, sb2.toString());
                sb2.setLength(length);
            }
        }

        public final String a() {
            StringBuilder sb2 = new StringBuilder();
            for (long j10 : this.f16921b) {
                sb2.append(' ');
                sb2.append(j10);
            }
            return sb2.toString();
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: classes.dex */
    public final class e {

        /* renamed from: a, reason: collision with root package name */
        public final File[] f16927a;

        public e(File[] fileArr) {
            this.f16927a = fileArr;
        }
    }

    public a(File file, long j10) {
        this.f16902a = file;
        this.f16903b = new File(file, "journal");
        this.f16904c = new File(file, "journal.tmp");
        this.f16905d = new File(file, "journal.bkp");
        this.f16907f = j10;
    }

    public static void C(File file) {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public static void a(a aVar, c cVar, boolean z10) {
        synchronized (aVar) {
            d dVar = cVar.f16916a;
            if (dVar.f16925f == cVar) {
                if (z10 && !dVar.f16924e) {
                    for (int i10 = 0; i10 < aVar.f16908i; i10++) {
                        if (cVar.f16917b[i10]) {
                            if (!dVar.f16923d[i10].exists()) {
                                cVar.a();
                                return;
                            }
                        } else {
                            cVar.a();
                            throw new IllegalStateException("Newly created entry didn't create value for index " + i10);
                        }
                    }
                }
                for (int i11 = 0; i11 < aVar.f16908i; i11++) {
                    File file = dVar.f16923d[i11];
                    if (z10) {
                        if (file.exists()) {
                            File file2 = dVar.f16922c[i11];
                            file.renameTo(file2);
                            long j10 = dVar.f16921b[i11];
                            long length = file2.length();
                            dVar.f16921b[i11] = length;
                            aVar.f16909p = (aVar.f16909p - j10) + length;
                        }
                    } else {
                        C(file);
                    }
                }
                aVar.f16912s++;
                dVar.f16925f = null;
                if (dVar.f16924e | z10) {
                    dVar.f16924e = true;
                    aVar.f16910q.append((CharSequence) "CLEAN");
                    aVar.f16910q.append(' ');
                    aVar.f16910q.append((CharSequence) dVar.f16920a);
                    aVar.f16910q.append((CharSequence) dVar.a());
                    aVar.f16910q.append('\n');
                    if (z10) {
                        aVar.f16913t++;
                        dVar.getClass();
                    }
                } else {
                    aVar.f16911r.remove(dVar.f16920a);
                    aVar.f16910q.append((CharSequence) "REMOVE");
                    aVar.f16910q.append(' ');
                    aVar.f16910q.append((CharSequence) dVar.f16920a);
                    aVar.f16910q.append('\n');
                }
                d0(aVar.f16910q);
                if (aVar.f16909p > aVar.f16907f || aVar.h0()) {
                    aVar.u.submit(aVar.f16914v);
                }
                return;
            }
            throw new IllegalStateException();
        }
    }

    public static void d0(Writer writer) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void h(Writer writer) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static a i0(File file, long j10) {
        if (j10 > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    u0(file2, file3, false);
                }
            }
            a aVar = new a(file, j10);
            if (aVar.f16903b.exists()) {
                try {
                    aVar.n0();
                    aVar.m0();
                    return aVar;
                } catch (IOException e10) {
                    System.out.println("DiskLruCache " + file + " is corrupt: " + e10.getMessage() + ", removing");
                    aVar.close();
                    i6.c.a(aVar.f16902a);
                }
            }
            file.mkdirs();
            a aVar2 = new a(file, j10);
            aVar2.t0();
            return aVar2;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public static void u0(File file, File file2, boolean z10) {
        if (z10) {
            C(file2);
        }
        if (file.renameTo(file2)) {
        } else {
            throw new IOException();
        }
    }

    public final c M(String str) {
        synchronized (this) {
            if (this.f16910q != null) {
                d dVar = this.f16911r.get(str);
                if (dVar == null) {
                    dVar = new d(str);
                    this.f16911r.put(str, dVar);
                } else if (dVar.f16925f != null) {
                    return null;
                }
                c cVar = new c(dVar);
                dVar.f16925f = cVar;
                this.f16910q.append((CharSequence) "DIRTY");
                this.f16910q.append(' ');
                this.f16910q.append((CharSequence) str);
                this.f16910q.append('\n');
                d0(this.f16910q);
                return cVar;
            }
            throw new IllegalStateException("cache is closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.f16910q == null) {
            return;
        }
        Iterator it = new ArrayList(this.f16911r.values()).iterator();
        while (it.hasNext()) {
            c cVar = ((d) it.next()).f16925f;
            if (cVar != null) {
                cVar.a();
            }
        }
        y0();
        h(this.f16910q);
        this.f16910q = null;
    }

    public final synchronized e e0(String str) {
        if (this.f16910q != null) {
            d dVar = this.f16911r.get(str);
            if (dVar == null) {
                return null;
            }
            if (!dVar.f16924e) {
                return null;
            }
            for (File file : dVar.f16922c) {
                if (!file.exists()) {
                    return null;
                }
            }
            this.f16912s++;
            this.f16910q.append((CharSequence) "READ");
            this.f16910q.append(' ');
            this.f16910q.append((CharSequence) str);
            this.f16910q.append('\n');
            if (h0()) {
                this.u.submit(this.f16914v);
            }
            return new e(dVar.f16922c);
        }
        throw new IllegalStateException("cache is closed");
    }

    public final boolean h0() {
        int i10 = this.f16912s;
        if (i10 >= 2000 && i10 >= this.f16911r.size()) {
            return true;
        }
        return false;
    }

    public final void m0() {
        C(this.f16904c);
        Iterator<d> it = this.f16911r.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            c cVar = next.f16925f;
            int i10 = this.f16908i;
            int i11 = 0;
            if (cVar == null) {
                while (i11 < i10) {
                    this.f16909p += next.f16921b[i11];
                    i11++;
                }
            } else {
                next.f16925f = null;
                while (i11 < i10) {
                    C(next.f16922c[i11]);
                    C(next.f16923d[i11]);
                    i11++;
                }
                it.remove();
            }
        }
    }

    public final void n0() {
        File file = this.f16903b;
        i6.b bVar = new i6.b(new FileInputStream(file), i6.c.f16934a);
        try {
            String a10 = bVar.a();
            String a11 = bVar.a();
            String a12 = bVar.a();
            String a13 = bVar.a();
            String a14 = bVar.a();
            if ("libcore.io.DiskLruCache".equals(a10) && "1".equals(a11) && Integer.toString(this.f16906e).equals(a12) && Integer.toString(this.f16908i).equals(a13) && "".equals(a14)) {
                boolean z10 = false;
                int i10 = 0;
                while (true) {
                    try {
                        s0(bVar.a());
                        i10++;
                    } catch (EOFException unused) {
                        this.f16912s = i10 - this.f16911r.size();
                        if (bVar.f16932e == -1) {
                            z10 = true;
                        }
                        if (z10) {
                            t0();
                        } else {
                            this.f16910q = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, true), i6.c.f16934a));
                        }
                        try {
                            bVar.close();
                            return;
                        } catch (RuntimeException e10) {
                            throw e10;
                        } catch (Exception unused2) {
                            return;
                        }
                    }
                }
            } else {
                throw new IOException("unexpected journal header: [" + a10 + ", " + a11 + ", " + a13 + ", " + a14 + "]");
            }
        } catch (Throwable th2) {
            try {
                bVar.close();
            } catch (RuntimeException e11) {
                throw e11;
            } catch (Exception unused3) {
            }
            throw th2;
        }
    }

    public final void s0(String str) {
        String substring;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i10 = indexOf + 1;
            int indexOf2 = str.indexOf(32, i10);
            LinkedHashMap<String, d> linkedHashMap = this.f16911r;
            if (indexOf2 == -1) {
                substring = str.substring(i10);
                if (indexOf == 6 && str.startsWith("REMOVE")) {
                    linkedHashMap.remove(substring);
                    return;
                }
            } else {
                substring = str.substring(i10, indexOf2);
            }
            d dVar = linkedHashMap.get(substring);
            if (dVar == null) {
                dVar = new d(substring);
                linkedHashMap.put(substring, dVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                String[] split = str.substring(indexOf2 + 1).split(" ");
                dVar.f16924e = true;
                dVar.f16925f = null;
                if (split.length == a.this.f16908i) {
                    for (int i11 = 0; i11 < split.length; i11++) {
                        try {
                            dVar.f16921b[i11] = Long.parseLong(split[i11]);
                        } catch (NumberFormatException unused) {
                            throw new IOException("unexpected journal line: " + Arrays.toString(split));
                        }
                    }
                    return;
                }
                throw new IOException("unexpected journal line: " + Arrays.toString(split));
            }
            if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                dVar.f16925f = new c(dVar);
                return;
            } else if (indexOf2 == -1 && indexOf == 4 && str.startsWith("READ")) {
                return;
            } else {
                throw new IOException("unexpected journal line: ".concat(str));
            }
        }
        throw new IOException("unexpected journal line: ".concat(str));
    }

    public final synchronized void t0() {
        BufferedWriter bufferedWriter = this.f16910q;
        if (bufferedWriter != null) {
            h(bufferedWriter);
        }
        BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f16904c), i6.c.f16934a));
        try {
            bufferedWriter2.write("libcore.io.DiskLruCache");
            bufferedWriter2.write("\n");
            bufferedWriter2.write("1");
            bufferedWriter2.write("\n");
            bufferedWriter2.write(Integer.toString(this.f16906e));
            bufferedWriter2.write("\n");
            bufferedWriter2.write(Integer.toString(this.f16908i));
            bufferedWriter2.write("\n");
            bufferedWriter2.write("\n");
            for (d dVar : this.f16911r.values()) {
                if (dVar.f16925f != null) {
                    bufferedWriter2.write("DIRTY " + dVar.f16920a + '\n');
                } else {
                    bufferedWriter2.write("CLEAN " + dVar.f16920a + dVar.a() + '\n');
                }
            }
            h(bufferedWriter2);
            if (this.f16903b.exists()) {
                u0(this.f16903b, this.f16905d, true);
            }
            u0(this.f16904c, this.f16903b, false);
            this.f16905d.delete();
            this.f16910q = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f16903b, true), i6.c.f16934a));
        } catch (Throwable th2) {
            h(bufferedWriter2);
            throw th2;
        }
    }

    public final void y0() {
        while (this.f16909p > this.f16907f) {
            String key = this.f16911r.entrySet().iterator().next().getKey();
            synchronized (this) {
                if (this.f16910q != null) {
                    d dVar = this.f16911r.get(key);
                    if (dVar != null && dVar.f16925f == null) {
                        for (int i10 = 0; i10 < this.f16908i; i10++) {
                            File file = dVar.f16922c[i10];
                            if (file.exists() && !file.delete()) {
                                throw new IOException("failed to delete " + file);
                            }
                            long j10 = this.f16909p;
                            long[] jArr = dVar.f16921b;
                            this.f16909p = j10 - jArr[i10];
                            jArr[i10] = 0;
                        }
                        this.f16912s++;
                        this.f16910q.append((CharSequence) "REMOVE");
                        this.f16910q.append(' ');
                        this.f16910q.append((CharSequence) key);
                        this.f16910q.append('\n');
                        this.f16911r.remove(key);
                        if (h0()) {
                            this.u.submit(this.f16914v);
                        }
                    }
                } else {
                    throw new IllegalStateException("cache is closed");
                }
            }
        }
    }
}
