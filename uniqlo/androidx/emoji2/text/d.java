package androidx.emoji2.text;

import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.Spanned;
import androidx.annotation.NonNull;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.emoji2.text.f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import n1.j;
import n1.k;

/* compiled from: EmojiCompat.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: i, reason: collision with root package name */
    public static final Object f3250i = new Object();

    /* renamed from: j, reason: collision with root package name */
    public static volatile d f3251j;

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final ReentrantReadWriteLock f3252a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final w.d f3253b;

    /* renamed from: c, reason: collision with root package name */
    public volatile int f3254c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final Handler f3255d;

    /* renamed from: e, reason: collision with root package name */
    @NonNull
    public final a f3256e;

    /* renamed from: f, reason: collision with root package name */
    @NonNull
    public final g f3257f;

    /* renamed from: g, reason: collision with root package name */
    public final int f3258g;
    public final androidx.emoji2.text.b h;

    /* compiled from: EmojiCompat.java */
    /* loaded from: classes.dex */
    public static final class a extends b {

        /* renamed from: b, reason: collision with root package name */
        public volatile androidx.emoji2.text.f f3259b;

        /* renamed from: c, reason: collision with root package name */
        public volatile androidx.emoji2.text.h f3260c;

        public a(d dVar) {
            super(dVar);
        }
    }

    /* compiled from: EmojiCompat.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final d f3261a;

        public b(d dVar) {
            this.f3261a = dVar;
        }
    }

    /* compiled from: EmojiCompat.java */
    /* loaded from: classes.dex */
    public static abstract class c {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public final g f3262a;

        /* renamed from: b, reason: collision with root package name */
        public int f3263b = 0;

        /* renamed from: c, reason: collision with root package name */
        @NonNull
        public final androidx.emoji2.text.b f3264c = new androidx.emoji2.text.b();

        public c(@NonNull g gVar) {
            this.f3262a = gVar;
        }
    }

    /* compiled from: EmojiCompat.java */
    /* renamed from: androidx.emoji2.text.d$d, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0031d {
    }

    /* compiled from: EmojiCompat.java */
    /* loaded from: classes.dex */
    public static class f implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final ArrayList f3265a;

        /* renamed from: b, reason: collision with root package name */
        public final int f3266b;

        public f(@NonNull List list, int i10, Throwable th2) {
            if (list != null) {
                this.f3265a = new ArrayList(list);
                this.f3266b = i10;
                return;
            }
            throw new NullPointerException("initCallbacks cannot be null");
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.f3265a;
            int size = arrayList.size();
            int i10 = 0;
            if (this.f3266b != 1) {
                while (i10 < size) {
                    ((e) arrayList.get(i10)).a();
                    i10++;
                }
            } else {
                while (i10 < size) {
                    ((e) arrayList.get(i10)).b();
                    i10++;
                }
            }
        }
    }

    /* compiled from: EmojiCompat.java */
    /* loaded from: classes.dex */
    public interface g {
        void a(@NonNull h hVar);
    }

    /* compiled from: EmojiCompat.java */
    /* loaded from: classes.dex */
    public static abstract class h {
        public abstract void a(Throwable th2);

        public abstract void b(@NonNull androidx.emoji2.text.h hVar);
    }

    /* compiled from: EmojiCompat.java */
    /* loaded from: classes.dex */
    public static class i {
    }

    public d(@NonNull EmojiCompatInitializer.a aVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f3252a = reentrantReadWriteLock;
        this.f3254c = 3;
        g gVar = aVar.f3262a;
        this.f3257f = gVar;
        int i10 = aVar.f3263b;
        this.f3258g = i10;
        this.h = aVar.f3264c;
        this.f3255d = new Handler(Looper.getMainLooper());
        this.f3253b = new w.d();
        a aVar2 = new a(this);
        this.f3256e = aVar2;
        reentrantReadWriteLock.writeLock().lock();
        if (i10 == 0) {
            try {
                this.f3254c = 0;
            } catch (Throwable th2) {
                this.f3252a.writeLock().unlock();
                throw th2;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                gVar.a(new androidx.emoji2.text.c(aVar2));
            } catch (Throwable th3) {
                d(th3);
            }
        }
    }

    @NonNull
    public static d a() {
        d dVar;
        boolean z10;
        synchronized (f3250i) {
            dVar = f3251j;
            if (dVar != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
            }
        }
        return dVar;
    }

    public final int b() {
        this.f3252a.readLock().lock();
        try {
            return this.f3254c;
        } finally {
            this.f3252a.readLock().unlock();
        }
    }

    public final void c() {
        boolean z10;
        boolean z11 = true;
        if (this.f3258g == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (b() != 1) {
                z11 = false;
            }
            if (z11) {
                return;
            }
            this.f3252a.writeLock().lock();
            try {
                if (this.f3254c == 0) {
                    return;
                }
                this.f3254c = 0;
                this.f3252a.writeLock().unlock();
                a aVar = this.f3256e;
                d dVar = aVar.f3261a;
                try {
                    dVar.f3257f.a(new androidx.emoji2.text.c(aVar));
                    return;
                } catch (Throwable th2) {
                    dVar.d(th2);
                    return;
                }
            } finally {
                this.f3252a.writeLock().unlock();
            }
        }
        throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
    }

    public final void d(Throwable th2) {
        ArrayList arrayList = new ArrayList();
        this.f3252a.writeLock().lock();
        try {
            this.f3254c = 2;
            arrayList.addAll(this.f3253b);
            this.f3253b.clear();
            this.f3252a.writeLock().unlock();
            this.f3255d.post(new f(arrayList, this.f3254c, th2));
        } catch (Throwable th3) {
            this.f3252a.writeLock().unlock();
            throw th3;
        }
    }

    public final void e() {
        ArrayList arrayList = new ArrayList();
        this.f3252a.writeLock().lock();
        try {
            this.f3254c = 1;
            arrayList.addAll(this.f3253b);
            this.f3253b.clear();
            this.f3252a.writeLock().unlock();
            this.f3255d.post(new f(arrayList, this.f3254c, null));
        } catch (Throwable th2) {
            this.f3252a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x00e1, code lost:
    
        if (r3.b(r15, r6, r13, r5.f3275d.f3291b) != false) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00e3, code lost:
    
        if (r0 != null) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00e5, code lost:
    
        r0 = new n1.k((android.text.Spannable) new android.text.SpannableString(r15));
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00ef, code lost:
    
        r10 = r5.f3275d.f3291b;
        r3.f3269a.getClass();
        r0.setSpan(new n1.j(r10), r6, r13, 33);
        r7 = r7 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0145 A[Catch: all -> 0x0175, TryCatch #0 {all -> 0x0175, blocks: (B:121:0x005a, B:124:0x005f, B:126:0x0063, B:128:0x0070, B:29:0x0080, B:31:0x0088, B:33:0x008b, B:35:0x008f, B:37:0x009b, B:39:0x009e, B:43:0x00ab, B:46:0x00b3, B:52:0x00cd, B:69:0x00d9, B:72:0x00e5, B:73:0x00ef, B:56:0x0104, B:59:0x010b, B:78:0x0110, B:81:0x011b, B:86:0x0120, B:88:0x0124, B:90:0x012a, B:92:0x012e, B:97:0x0139, B:100:0x0145, B:101:0x014b, B:103:0x015e, B:27:0x0076), top: B:120:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x015e A[Catch: all -> 0x0175, TRY_LEAVE, TryCatch #0 {all -> 0x0175, blocks: (B:121:0x005a, B:124:0x005f, B:126:0x0063, B:128:0x0070, B:29:0x0080, B:31:0x0088, B:33:0x008b, B:35:0x008f, B:37:0x009b, B:39:0x009e, B:43:0x00ab, B:46:0x00b3, B:52:0x00cd, B:69:0x00d9, B:72:0x00e5, B:73:0x00ef, B:56:0x0104, B:59:0x010b, B:78:0x0110, B:81:0x011b, B:86:0x0120, B:88:0x0124, B:90:0x012a, B:92:0x012e, B:97:0x0139, B:100:0x0145, B:101:0x014b, B:103:0x015e, B:27:0x0076), top: B:120:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008f A[Catch: all -> 0x0175, TryCatch #0 {all -> 0x0175, blocks: (B:121:0x005a, B:124:0x005f, B:126:0x0063, B:128:0x0070, B:29:0x0080, B:31:0x0088, B:33:0x008b, B:35:0x008f, B:37:0x009b, B:39:0x009e, B:43:0x00ab, B:46:0x00b3, B:52:0x00cd, B:69:0x00d9, B:72:0x00e5, B:73:0x00ef, B:56:0x0104, B:59:0x010b, B:78:0x0110, B:81:0x011b, B:86:0x0120, B:88:0x0124, B:90:0x012a, B:92:0x012e, B:97:0x0139, B:100:0x0145, B:101:0x014b, B:103:0x015e, B:27:0x0076), top: B:120:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0110 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence f(int i10, int i11, CharSequence charSequence) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        f.a aVar;
        int codePointAt;
        int i12;
        int i13;
        int a10;
        n1.f[] fVarArr;
        boolean z14 = false;
        if (b() == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (i10 >= 0) {
                if (i11 >= 0) {
                    if (i10 <= i11) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    u0.g.a("start should be <= than end", z11);
                    k kVar = null;
                    if (charSequence == null) {
                        return null;
                    }
                    if (i10 <= charSequence.length()) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    u0.g.a("start should be < than charSequence length", z12);
                    if (i11 <= charSequence.length()) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    u0.g.a("end should be < than charSequence length", z13);
                    if (charSequence.length() != 0 && i10 != i11) {
                        androidx.emoji2.text.f fVar = this.f3256e.f3259b;
                        fVar.getClass();
                        boolean z15 = charSequence instanceof n1.i;
                        if (z15) {
                            ((n1.i) charSequence).a();
                        }
                        if (!z15) {
                            try {
                                if (!(charSequence instanceof Spannable)) {
                                    if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i10 - 1, i11 + 1, n1.f.class) <= i11) {
                                        kVar = new k(charSequence);
                                    }
                                    if (kVar != null && (fVarArr = (n1.f[]) kVar.getSpans(i10, i11, n1.f.class)) != null && fVarArr.length > 0) {
                                        for (n1.f fVar2 : fVarArr) {
                                            int spanStart = kVar.getSpanStart(fVar2);
                                            int spanEnd = kVar.getSpanEnd(fVar2);
                                            if (spanStart != i11) {
                                                kVar.removeSpan(fVar2);
                                            }
                                            i10 = Math.min(spanStart, i10);
                                            i11 = Math.max(spanEnd, i11);
                                        }
                                    }
                                    if (i10 != i11 && i10 < charSequence.length()) {
                                        aVar = new f.a(fVar.f3270b.f3288c);
                                        codePointAt = Character.codePointAt(charSequence, i10);
                                        int i14 = 0;
                                        loop1: while (true) {
                                            i12 = codePointAt;
                                            while (true) {
                                                i13 = i10;
                                                while (i10 < i11 && i14 < Integer.MAX_VALUE) {
                                                    a10 = aVar.a(i12);
                                                    if (a10 == 1) {
                                                        if (a10 != 2) {
                                                            if (a10 == 3) {
                                                                break;
                                                            }
                                                        } else {
                                                            i10 += Character.charCount(i12);
                                                            if (i10 < i11) {
                                                                i12 = Character.codePointAt(charSequence, i10);
                                                            }
                                                        }
                                                    } else {
                                                        i10 = Character.charCount(Character.codePointAt(charSequence, i13)) + i13;
                                                        if (i10 < i11) {
                                                            i12 = Character.codePointAt(charSequence, i10);
                                                        }
                                                    }
                                                }
                                            }
                                            codePointAt = i12;
                                        }
                                        if (aVar.f3272a == 2 && aVar.f3274c.f3291b != null && (aVar.f3277f > 1 || aVar.c())) {
                                            z14 = true;
                                        }
                                        if (z14 && i14 < Integer.MAX_VALUE && !fVar.b(charSequence, i13, i10, aVar.f3274c.f3291b)) {
                                            if (kVar == null) {
                                                kVar = new k(charSequence);
                                            }
                                            n1.e eVar = aVar.f3274c.f3291b;
                                            fVar.f3269a.getClass();
                                            kVar.setSpan(new j(eVar), i13, i10, 33);
                                        }
                                        if (kVar == null) {
                                            Spannable spannable = kVar.f23839b;
                                            if (z15) {
                                                ((n1.i) charSequence).b();
                                            }
                                            return spannable;
                                        }
                                        if (!z15) {
                                            return charSequence;
                                        }
                                        return charSequence;
                                    }
                                    return charSequence;
                                }
                            } finally {
                                if (z15) {
                                    ((n1.i) charSequence).b();
                                }
                            }
                        }
                        kVar = new k((Spannable) charSequence);
                        if (kVar != null) {
                            while (r7 < r6) {
                            }
                        }
                        if (i10 != i11) {
                            aVar = new f.a(fVar.f3270b.f3288c);
                            codePointAt = Character.codePointAt(charSequence, i10);
                            int i142 = 0;
                            loop1: while (true) {
                                i12 = codePointAt;
                                while (true) {
                                    i13 = i10;
                                    while (i10 < i11) {
                                        a10 = aVar.a(i12);
                                        if (a10 == 1) {
                                        }
                                    }
                                }
                                codePointAt = i12;
                            }
                            if (aVar.f3272a == 2) {
                                z14 = true;
                            }
                            if (z14) {
                                if (kVar == null) {
                                }
                                n1.e eVar2 = aVar.f3274c.f3291b;
                                fVar.f3269a.getClass();
                                kVar.setSpan(new j(eVar2), i13, i10, 33);
                            }
                            if (kVar == null) {
                            }
                        }
                        return charSequence;
                    }
                    return charSequence;
                }
                throw new IllegalArgumentException("end cannot be negative");
            }
            throw new IllegalArgumentException("start cannot be negative");
        }
        throw new IllegalStateException("Not initialized yet");
    }

    public final void g(@NonNull e eVar) {
        if (eVar != null) {
            this.f3252a.writeLock().lock();
            try {
                if (this.f3254c != 1 && this.f3254c != 2) {
                    this.f3253b.add(eVar);
                    return;
                }
                this.f3255d.post(new f(Arrays.asList(eVar), this.f3254c, null));
                return;
            } finally {
                this.f3252a.writeLock().unlock();
            }
        }
        throw new NullPointerException("initCallback cannot be null");
    }

    /* compiled from: EmojiCompat.java */
    /* loaded from: classes.dex */
    public static abstract class e {
        public void a() {
        }

        public void b() {
        }
    }
}
