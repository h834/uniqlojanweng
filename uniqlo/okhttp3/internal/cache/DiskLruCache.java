package okhttp3.internal.cache;

import aj.t;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import mt.b0;
import mt.d0;
import mt.f;
import mt.i;
import mt.n;
import mt.r;
import mt.s;
import mt.v;
import mt.w;
import mt.x;
import okhttp3.internal.Util;
import okhttp3.internal.cache.DiskLruCache;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.io.FileSystem;
import okhttp3.internal.platform.Platform;
import org.jetbrains.annotations.NotNull;

/* compiled from: DiskLruCache.kt */
@Metadata
/* loaded from: classes2.dex */
public final class DiskLruCache implements Closeable, Flushable {

    @NotNull
    public static final String D;

    @NotNull
    public static final String E;

    @NotNull
    public static final String F;

    @NotNull
    public static final String G;

    @NotNull
    public static final String H;
    public static final long I;

    @NotNull
    public static final Regex J;

    @NotNull
    public static final String K;

    @NotNull
    public static final String L;

    @NotNull
    public static final String M;

    @NotNull
    public static final String N;
    public long A;

    @NotNull
    public final TaskQueue B;

    @NotNull
    public final DiskLruCache$cleanupTask$1 C;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final FileSystem f26191a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final File f26192b;

    /* renamed from: c, reason: collision with root package name */
    public final int f26193c;

    /* renamed from: d, reason: collision with root package name */
    public final int f26194d;

    /* renamed from: e, reason: collision with root package name */
    public final long f26195e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final File f26196f;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final File f26197i;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final File f26198p;

    /* renamed from: q, reason: collision with root package name */
    public long f26199q;

    /* renamed from: r, reason: collision with root package name */
    public i f26200r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap<String, Entry> f26201s;

    /* renamed from: t, reason: collision with root package name */
    public int f26202t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f26203v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f26204w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f26205x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f26206y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f26207z;

    /* compiled from: DiskLruCache.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }
    }

    /* compiled from: DiskLruCache.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public final class Editor {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final Entry f26208a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean[] f26209b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f26210c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ DiskLruCache f26211d;

        public Editor(@NotNull DiskLruCache this$0, Entry entry) {
            boolean[] zArr;
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(entry, "entry");
            this.f26211d = this$0;
            this.f26208a = entry;
            if (entry.f26218e) {
                zArr = null;
            } else {
                zArr = new boolean[this$0.f26194d];
            }
            this.f26209b = zArr;
        }

        public final void a() {
            DiskLruCache diskLruCache = this.f26211d;
            synchronized (diskLruCache) {
                if (!this.f26210c) {
                    if (Intrinsics.a(this.f26208a.f26220g, this)) {
                        diskLruCache.h(this, false);
                    }
                    this.f26210c = true;
                    Unit unit = Unit.f21786a;
                } else {
                    throw new IllegalStateException("Check failed.".toString());
                }
            }
        }

        public final void b() {
            DiskLruCache diskLruCache = this.f26211d;
            synchronized (diskLruCache) {
                if (!this.f26210c) {
                    if (Intrinsics.a(this.f26208a.f26220g, this)) {
                        diskLruCache.h(this, true);
                    }
                    this.f26210c = true;
                    Unit unit = Unit.f21786a;
                } else {
                    throw new IllegalStateException("Check failed.".toString());
                }
            }
        }

        public final void c() {
            Entry entry = this.f26208a;
            if (Intrinsics.a(entry.f26220g, this)) {
                DiskLruCache diskLruCache = this.f26211d;
                if (diskLruCache.f26203v) {
                    diskLruCache.h(this, false);
                } else {
                    entry.f26219f = true;
                }
            }
        }

        @NotNull
        public final b0 d(int i10) {
            DiskLruCache diskLruCache = this.f26211d;
            synchronized (diskLruCache) {
                if (!this.f26210c) {
                    if (!Intrinsics.a(this.f26208a.f26220g, this)) {
                        return new f();
                    }
                    if (!this.f26208a.f26218e) {
                        boolean[] zArr = this.f26209b;
                        Intrinsics.c(zArr);
                        zArr[i10] = true;
                    }
                    try {
                        return new FaultHidingSink(diskLruCache.f26191a.b((File) this.f26208a.f26217d.get(i10)), new DiskLruCache$Editor$newSink$1$1(diskLruCache, this));
                    } catch (FileNotFoundException unused) {
                        return new f();
                    }
                }
                throw new IllegalStateException("Check failed.".toString());
            }
        }
    }

    /* compiled from: DiskLruCache.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public final class Entry {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f26214a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final long[] f26215b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final ArrayList f26216c;

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final ArrayList f26217d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f26218e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f26219f;

        /* renamed from: g, reason: collision with root package name */
        public Editor f26220g;
        public int h;

        /* renamed from: i, reason: collision with root package name */
        public long f26221i;

        /* renamed from: j, reason: collision with root package name */
        public final /* synthetic */ DiskLruCache f26222j;

        public Entry(@NotNull DiskLruCache this$0, String key) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(key, "key");
            this.f26222j = this$0;
            this.f26214a = key;
            this.f26215b = new long[this$0.f26194d];
            this.f26216c = new ArrayList();
            this.f26217d = new ArrayList();
            StringBuilder sb2 = new StringBuilder(key);
            sb2.append('.');
            int length = sb2.length();
            for (int i10 = 0; i10 < this$0.f26194d; i10++) {
                sb2.append(i10);
                this.f26216c.add(new File(this.f26222j.f26192b, sb2.toString()));
                sb2.append(".tmp");
                this.f26217d.add(new File(this.f26222j.f26192b, sb2.toString()));
                sb2.setLength(length);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v5, types: [okhttp3.internal.cache.DiskLruCache$Entry$newSource$1] */
        public final Snapshot a() {
            byte[] bArr = Util.f26162a;
            if (!this.f26218e) {
                return null;
            }
            final DiskLruCache diskLruCache = this.f26222j;
            if (!diskLruCache.f26203v && (this.f26220g != null || this.f26219f)) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            long[] jArr = (long[]) this.f26215b.clone();
            try {
                int i10 = diskLruCache.f26194d;
                int i11 = 0;
                while (i11 < i10) {
                    int i12 = i11 + 1;
                    final r a10 = diskLruCache.f26191a.a((File) this.f26216c.get(i11));
                    if (!diskLruCache.f26203v) {
                        this.h++;
                        a10 = new n(diskLruCache, this) { // from class: okhttp3.internal.cache.DiskLruCache$Entry$newSource$1

                            /* renamed from: b, reason: collision with root package name */
                            public boolean f26223b;

                            /* renamed from: d, reason: collision with root package name */
                            public final /* synthetic */ DiskLruCache f26225d;

                            /* renamed from: e, reason: collision with root package name */
                            public final /* synthetic */ DiskLruCache.Entry f26226e;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(d0.this);
                                this.f26225d = diskLruCache;
                                this.f26226e = this;
                            }

                            @Override // mt.n, mt.d0, java.io.Closeable, java.lang.AutoCloseable
                            public final void close() {
                                super.close();
                                if (!this.f26223b) {
                                    this.f26223b = true;
                                    DiskLruCache diskLruCache2 = this.f26225d;
                                    DiskLruCache.Entry entry = this.f26226e;
                                    synchronized (diskLruCache2) {
                                        int i13 = entry.h - 1;
                                        entry.h = i13;
                                        if (i13 == 0 && entry.f26219f) {
                                            diskLruCache2.s0(entry);
                                        }
                                        Unit unit = Unit.f21786a;
                                    }
                                }
                            }
                        };
                    }
                    arrayList.add(a10);
                    i11 = i12;
                }
                return new Snapshot(this.f26222j, this.f26214a, this.f26221i, arrayList, jArr);
            } catch (FileNotFoundException unused) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Util.c((d0) it.next());
                }
                try {
                    diskLruCache.s0(this);
                } catch (IOException unused2) {
                }
                return null;
            }
        }
    }

    /* compiled from: DiskLruCache.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public final class Snapshot implements Closeable {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f26227a;

        /* renamed from: b, reason: collision with root package name */
        public final long f26228b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final List<d0> f26229c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ DiskLruCache f26230d;

        public Snapshot(@NotNull DiskLruCache this$0, String key, @NotNull long j10, @NotNull ArrayList sources, long[] lengths) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(sources, "sources");
            Intrinsics.checkNotNullParameter(lengths, "lengths");
            this.f26230d = this$0;
            this.f26227a = key;
            this.f26228b = j10;
            this.f26229c = sources;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            Iterator<d0> it = this.f26229c.iterator();
            while (it.hasNext()) {
                Util.c(it.next());
            }
        }
    }

    static {
        new Companion(0);
        D = "journal";
        E = "journal.tmp";
        F = "journal.bkp";
        G = "libcore.io.DiskLruCache";
        H = "1";
        I = -1L;
        J = new Regex("[a-z0-9_-]{1,120}");
        K = "CLEAN";
        L = "DIRTY";
        M = "REMOVE";
        N = "READ";
    }

    /* JADX WARN: Type inference failed for: r10v2, types: [okhttp3.internal.cache.DiskLruCache$cleanupTask$1] */
    public DiskLruCache(@NotNull FileSystem fileSystem, @NotNull File directory, long j10, @NotNull TaskRunner taskRunner) {
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        this.f26191a = fileSystem;
        this.f26192b = directory;
        this.f26193c = 201105;
        this.f26194d = 2;
        this.f26195e = j10;
        this.f26201s = new LinkedHashMap<>(0, 0.75f, true);
        this.B = taskRunner.f();
        final String i10 = Intrinsics.i(" Cache", Util.f26168g);
        this.C = new Task(i10) { // from class: okhttp3.internal.cache.DiskLruCache$cleanupTask$1
            @Override // okhttp3.internal.concurrent.Task
            public final long a() {
                DiskLruCache diskLruCache = DiskLruCache.this;
                synchronized (diskLruCache) {
                    if (!diskLruCache.f26204w || diskLruCache.f26205x) {
                        return -1L;
                    }
                    try {
                        diskLruCache.t0();
                    } catch (IOException unused) {
                        diskLruCache.f26206y = true;
                    }
                    try {
                        if (diskLruCache.e0()) {
                            diskLruCache.n0();
                            diskLruCache.f26202t = 0;
                        }
                    } catch (IOException unused2) {
                        diskLruCache.f26207z = true;
                        diskLruCache.f26200r = s.a(new f());
                    }
                    return -1L;
                }
            }
        };
        if (j10 > 0) {
            this.f26196f = new File(directory, D);
            this.f26197i = new File(directory, E);
            this.f26198p = new File(directory, F);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0".toString());
    }

    public static void u0(String str) {
        if (J.c(str)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + str + '\"').toString());
    }

    public final synchronized Editor C(long j10, @NotNull String key) {
        Editor editor;
        Intrinsics.checkNotNullParameter(key, "key");
        d0();
        a();
        u0(key);
        Entry entry = this.f26201s.get(key);
        if (j10 != I && (entry == null || entry.f26221i != j10)) {
            return null;
        }
        if (entry == null) {
            editor = null;
        } else {
            editor = entry.f26220g;
        }
        if (editor != null) {
            return null;
        }
        if (entry != null && entry.h != 0) {
            return null;
        }
        if (!this.f26206y && !this.f26207z) {
            i iVar = this.f26200r;
            Intrinsics.c(iVar);
            iVar.Q(L).writeByte(32).Q(key).writeByte(10);
            iVar.flush();
            if (this.u) {
                return null;
            }
            if (entry == null) {
                entry = new Entry(this, key);
                this.f26201s.put(key, entry);
            }
            Editor editor2 = new Editor(this, entry);
            entry.f26220g = editor2;
            return editor2;
        }
        this.B.c(this.C, 0L);
        return null;
    }

    public final synchronized Snapshot M(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        d0();
        a();
        u0(key);
        Entry entry = this.f26201s.get(key);
        if (entry == null) {
            return null;
        }
        Snapshot a10 = entry.a();
        if (a10 == null) {
            return null;
        }
        this.f26202t++;
        i iVar = this.f26200r;
        Intrinsics.c(iVar);
        iVar.Q(N).writeByte(32).Q(key).writeByte(10);
        if (e0()) {
            this.B.c(this.C, 0L);
        }
        return a10;
    }

    public final synchronized void a() {
        if (!(!this.f26205x)) {
            throw new IllegalStateException("cache is closed".toString());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.f26204w && !this.f26205x) {
            Collection<Entry> values = this.f26201s.values();
            Intrinsics.checkNotNullExpressionValue(values, "lruEntries.values");
            int i10 = 0;
            Object[] array = values.toArray(new Entry[0]);
            if (array != null) {
                Entry[] entryArr = (Entry[]) array;
                int length = entryArr.length;
                while (i10 < length) {
                    Entry entry = entryArr[i10];
                    i10++;
                    Editor editor = entry.f26220g;
                    if (editor != null && editor != null) {
                        editor.c();
                    }
                }
                t0();
                i iVar = this.f26200r;
                Intrinsics.c(iVar);
                iVar.close();
                this.f26200r = null;
                this.f26205x = true;
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        this.f26205x = true;
    }

    public final synchronized void d0() {
        boolean z10;
        byte[] bArr = Util.f26162a;
        if (this.f26204w) {
            return;
        }
        if (this.f26191a.d(this.f26198p)) {
            if (this.f26191a.d(this.f26196f)) {
                this.f26191a.f(this.f26198p);
            } else {
                this.f26191a.e(this.f26198p, this.f26196f);
            }
        }
        FileSystem fileSystem = this.f26191a;
        File file = this.f26198p;
        Intrinsics.checkNotNullParameter(fileSystem, "<this>");
        Intrinsics.checkNotNullParameter(file, "file");
        v b9 = fileSystem.b(file);
        try {
            try {
                fileSystem.f(file);
                t.F(b9, null);
                z10 = true;
            } catch (IOException unused) {
                Unit unit = Unit.f21786a;
                t.F(b9, null);
                fileSystem.f(file);
                z10 = false;
            }
            this.f26203v = z10;
            if (this.f26191a.d(this.f26196f)) {
                try {
                    i0();
                    h0();
                    this.f26204w = true;
                    return;
                } catch (IOException e10) {
                    Platform.f26585a.getClass();
                    Platform platform = Platform.f26586b;
                    String str = "DiskLruCache " + this.f26192b + " is corrupt: " + ((Object) e10.getMessage()) + ", removing";
                    platform.getClass();
                    Platform.i(5, str, e10);
                    try {
                        close();
                        this.f26191a.c(this.f26192b);
                        this.f26205x = false;
                    } catch (Throwable th2) {
                        this.f26205x = false;
                        throw th2;
                    }
                }
            }
            n0();
            this.f26204w = true;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                t.F(b9, th3);
                throw th4;
            }
        }
    }

    public final boolean e0() {
        int i10 = this.f26202t;
        if (i10 >= 2000 && i10 >= this.f26201s.size()) {
            return true;
        }
        return false;
    }

    @Override // java.io.Flushable
    public final synchronized void flush() {
        if (!this.f26204w) {
            return;
        }
        a();
        t0();
        i iVar = this.f26200r;
        Intrinsics.c(iVar);
        iVar.flush();
    }

    public final synchronized void h(@NotNull Editor editor, boolean z10) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Entry entry = editor.f26208a;
        if (Intrinsics.a(entry.f26220g, editor)) {
            int i10 = 0;
            if (z10 && !entry.f26218e) {
                int i11 = this.f26194d;
                int i12 = 0;
                while (i12 < i11) {
                    int i13 = i12 + 1;
                    boolean[] zArr = editor.f26209b;
                    Intrinsics.c(zArr);
                    if (zArr[i12]) {
                        if (!this.f26191a.d((File) entry.f26217d.get(i12))) {
                            editor.a();
                            return;
                        }
                        i12 = i13;
                    } else {
                        editor.a();
                        throw new IllegalStateException(Intrinsics.i(Integer.valueOf(i12), "Newly created entry didn't create value for index "));
                    }
                }
            }
            int i14 = this.f26194d;
            int i15 = 0;
            while (i15 < i14) {
                int i16 = i15 + 1;
                File file = (File) entry.f26217d.get(i15);
                if (z10 && !entry.f26219f) {
                    if (this.f26191a.d(file)) {
                        File file2 = (File) entry.f26216c.get(i15);
                        this.f26191a.e(file, file2);
                        long j10 = entry.f26215b[i15];
                        long h = this.f26191a.h(file2);
                        entry.f26215b[i15] = h;
                        this.f26199q = (this.f26199q - j10) + h;
                    }
                } else {
                    this.f26191a.f(file);
                }
                i15 = i16;
            }
            entry.f26220g = null;
            if (entry.f26219f) {
                s0(entry);
                return;
            }
            this.f26202t++;
            i writer = this.f26200r;
            Intrinsics.c(writer);
            if (!entry.f26218e && !z10) {
                this.f26201s.remove(entry.f26214a);
                writer.Q(M).writeByte(32);
                writer.Q(entry.f26214a);
                writer.writeByte(10);
                writer.flush();
                if (this.f26199q <= this.f26195e || e0()) {
                    this.B.c(this.C, 0L);
                }
                return;
            }
            entry.f26218e = true;
            writer.Q(K).writeByte(32);
            writer.Q(entry.f26214a);
            Intrinsics.checkNotNullParameter(writer, "writer");
            long[] jArr = entry.f26215b;
            int length = jArr.length;
            while (i10 < length) {
                long j11 = jArr[i10];
                i10++;
                writer.writeByte(32).A0(j11);
            }
            writer.writeByte(10);
            if (z10) {
                long j12 = this.A;
                this.A = 1 + j12;
                entry.f26221i = j12;
            }
            writer.flush();
            if (this.f26199q <= this.f26195e) {
            }
            this.B.c(this.C, 0L);
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final void h0() {
        File file = this.f26197i;
        FileSystem fileSystem = this.f26191a;
        fileSystem.f(file);
        Iterator<Entry> it = this.f26201s.values().iterator();
        while (it.hasNext()) {
            Entry next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "i.next()");
            Entry entry = next;
            Editor editor = entry.f26220g;
            int i10 = this.f26194d;
            int i11 = 0;
            if (editor == null) {
                while (i11 < i10) {
                    this.f26199q += entry.f26215b[i11];
                    i11++;
                }
            } else {
                entry.f26220g = null;
                while (i11 < i10) {
                    fileSystem.f((File) entry.f26216c.get(i11));
                    fileSystem.f((File) entry.f26217d.get(i11));
                    i11++;
                }
                it.remove();
            }
        }
    }

    public final void i0() {
        boolean z10;
        File file = this.f26196f;
        FileSystem fileSystem = this.f26191a;
        x b9 = s.b(fileSystem.a(file));
        try {
            String g0 = b9.g0();
            String g02 = b9.g0();
            String g03 = b9.g0();
            String g04 = b9.g0();
            String g05 = b9.g0();
            if (Intrinsics.a(G, g0) && Intrinsics.a(H, g02) && Intrinsics.a(String.valueOf(this.f26193c), g03) && Intrinsics.a(String.valueOf(this.f26194d), g04)) {
                int i10 = 0;
                if (g05.length() > 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    while (true) {
                        try {
                            m0(b9.g0());
                            i10++;
                        } catch (EOFException unused) {
                            this.f26202t = i10 - this.f26201s.size();
                            if (!b9.z()) {
                                n0();
                            } else {
                                this.f26200r = s.a(new FaultHidingSink(fileSystem.g(file), new DiskLruCache$newJournalWriter$faultHidingSink$1(this)));
                            }
                            Unit unit = Unit.f21786a;
                            t.F(b9, null);
                            return;
                        }
                    }
                }
            }
            throw new IOException("unexpected journal header: [" + g0 + ", " + g02 + ", " + g04 + ", " + g05 + ']');
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                t.F(b9, th2);
                throw th3;
            }
        }
    }

    public final void m0(String str) {
        String substring;
        int i10 = 0;
        int w10 = kotlin.text.r.w(str, ' ', 0, false, 6);
        if (w10 != -1) {
            int i11 = w10 + 1;
            int w11 = kotlin.text.r.w(str, ' ', i11, false, 4);
            LinkedHashMap<String, Entry> linkedHashMap = this.f26201s;
            if (w11 == -1) {
                substring = str.substring(i11);
                Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String).substring(startIndex)");
                String str2 = M;
                if (w10 == str2.length() && kotlin.text.n.p(str, str2)) {
                    linkedHashMap.remove(substring);
                    return;
                }
            } else {
                substring = str.substring(i11, w11);
                Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            Entry entry = linkedHashMap.get(substring);
            if (entry == null) {
                entry = new Entry(this, substring);
                linkedHashMap.put(substring, entry);
            }
            if (w11 != -1) {
                String str3 = K;
                if (w10 == str3.length() && kotlin.text.n.p(str, str3)) {
                    String substring2 = str.substring(w11 + 1);
                    Intrinsics.checkNotNullExpressionValue(substring2, "this as java.lang.String).substring(startIndex)");
                    List strings = kotlin.text.r.K(substring2, new char[]{' '});
                    entry.f26218e = true;
                    entry.f26220g = null;
                    Intrinsics.checkNotNullParameter(strings, "strings");
                    if (strings.size() == entry.f26222j.f26194d) {
                        try {
                            int size = strings.size();
                            while (i10 < size) {
                                int i12 = i10 + 1;
                                entry.f26215b[i10] = Long.parseLong((String) strings.get(i10));
                                i10 = i12;
                            }
                            return;
                        } catch (NumberFormatException unused) {
                            throw new IOException(Intrinsics.i(strings, "unexpected journal line: "));
                        }
                    }
                    throw new IOException(Intrinsics.i(strings, "unexpected journal line: "));
                }
            }
            if (w11 == -1) {
                String str4 = L;
                if (w10 == str4.length() && kotlin.text.n.p(str, str4)) {
                    entry.f26220g = new Editor(this, entry);
                    return;
                }
            }
            if (w11 == -1) {
                String str5 = N;
                if (w10 == str5.length() && kotlin.text.n.p(str, str5)) {
                    return;
                }
            }
            throw new IOException(Intrinsics.i(str, "unexpected journal line: "));
        }
        throw new IOException(Intrinsics.i(str, "unexpected journal line: "));
    }

    public final synchronized void n0() {
        i iVar = this.f26200r;
        if (iVar != null) {
            iVar.close();
        }
        w writer = s.a(this.f26191a.b(this.f26197i));
        try {
            writer.Q(G);
            writer.writeByte(10);
            writer.Q(H);
            writer.writeByte(10);
            writer.A0(this.f26193c);
            writer.writeByte(10);
            writer.A0(this.f26194d);
            writer.writeByte(10);
            writer.writeByte(10);
            Iterator<Entry> it = this.f26201s.values().iterator();
            while (true) {
                int i10 = 0;
                if (!it.hasNext()) {
                    break;
                }
                Entry next = it.next();
                if (next.f26220g != null) {
                    writer.Q(L);
                    writer.writeByte(32);
                    writer.Q(next.f26214a);
                    writer.writeByte(10);
                } else {
                    writer.Q(K);
                    writer.writeByte(32);
                    writer.Q(next.f26214a);
                    Intrinsics.checkNotNullParameter(writer, "writer");
                    long[] jArr = next.f26215b;
                    int length = jArr.length;
                    while (i10 < length) {
                        long j10 = jArr[i10];
                        i10++;
                        writer.writeByte(32);
                        writer.A0(j10);
                    }
                    writer.writeByte(10);
                }
            }
            Unit unit = Unit.f21786a;
            t.F(writer, null);
            if (this.f26191a.d(this.f26196f)) {
                this.f26191a.e(this.f26196f, this.f26198p);
            }
            this.f26191a.e(this.f26197i, this.f26196f);
            this.f26191a.f(this.f26198p);
            this.f26200r = s.a(new FaultHidingSink(this.f26191a.g(this.f26196f), new DiskLruCache$newJournalWriter$faultHidingSink$1(this)));
            this.u = false;
            this.f26207z = false;
        } finally {
        }
    }

    public final void s0(@NotNull Entry entry) {
        i iVar;
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (!this.f26203v) {
            if (entry.h > 0 && (iVar = this.f26200r) != null) {
                iVar.Q(L);
                iVar.writeByte(32);
                iVar.Q(entry.f26214a);
                iVar.writeByte(10);
                iVar.flush();
            }
            if (entry.h > 0 || entry.f26220g != null) {
                entry.f26219f = true;
                return;
            }
        }
        Editor editor = entry.f26220g;
        if (editor != null) {
            editor.c();
        }
        for (int i10 = 0; i10 < this.f26194d; i10++) {
            this.f26191a.f((File) entry.f26216c.get(i10));
            long j10 = this.f26199q;
            long[] jArr = entry.f26215b;
            this.f26199q = j10 - jArr[i10];
            jArr[i10] = 0;
        }
        this.f26202t++;
        i iVar2 = this.f26200r;
        String str = entry.f26214a;
        if (iVar2 != null) {
            iVar2.Q(M);
            iVar2.writeByte(32);
            iVar2.Q(str);
            iVar2.writeByte(10);
        }
        this.f26201s.remove(str);
        if (e0()) {
            this.B.c(this.C, 0L);
        }
    }

    public final void t0() {
        boolean z10;
        do {
            z10 = false;
            if (this.f26199q > this.f26195e) {
                Iterator<Entry> it = this.f26201s.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Entry toEvict = it.next();
                    if (!toEvict.f26219f) {
                        Intrinsics.checkNotNullExpressionValue(toEvict, "toEvict");
                        s0(toEvict);
                        z10 = true;
                        break;
                    }
                }
            } else {
                this.f26206y = false;
                return;
            }
        } while (z10);
    }
}
