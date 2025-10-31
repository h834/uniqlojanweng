package androidx.media3.exoplayer.drm;

import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.activity.n;
import androidx.media3.common.g;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.b;
import androidx.media3.exoplayer.drm.f;
import androidx.media3.exoplayer.upstream.b;
import d2.k;
import d2.y;
import i2.i0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import t2.j;
import xd.t;

/* loaded from: classes.dex */
public final class DefaultDrmSession implements DrmSession {

    /* renamed from: a, reason: collision with root package name */
    public final List<g.b> f4587a;

    /* renamed from: b, reason: collision with root package name */
    public final f f4588b;

    /* renamed from: c, reason: collision with root package name */
    public final a f4589c;

    /* renamed from: d, reason: collision with root package name */
    public final b f4590d;

    /* renamed from: e, reason: collision with root package name */
    public final int f4591e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f4592f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f4593g;
    public final HashMap<String, String> h;

    /* renamed from: i, reason: collision with root package name */
    public final d2.f<b.a> f4594i;

    /* renamed from: j, reason: collision with root package name */
    public final androidx.media3.exoplayer.upstream.b f4595j;

    /* renamed from: k, reason: collision with root package name */
    public final i0 f4596k;

    /* renamed from: l, reason: collision with root package name */
    public final i f4597l;

    /* renamed from: m, reason: collision with root package name */
    public final UUID f4598m;

    /* renamed from: n, reason: collision with root package name */
    public final Looper f4599n;

    /* renamed from: o, reason: collision with root package name */
    public final e f4600o;

    /* renamed from: p, reason: collision with root package name */
    public int f4601p;

    /* renamed from: q, reason: collision with root package name */
    public int f4602q;

    /* renamed from: r, reason: collision with root package name */
    public HandlerThread f4603r;

    /* renamed from: s, reason: collision with root package name */
    public c f4604s;

    /* renamed from: t, reason: collision with root package name */
    public g2.b f4605t;
    public DrmSession.DrmSessionException u;

    /* renamed from: v, reason: collision with root package name */
    public byte[] f4606v;

    /* renamed from: w, reason: collision with root package name */
    public byte[] f4607w;

    /* renamed from: x, reason: collision with root package name */
    public f.a f4608x;

    /* renamed from: y, reason: collision with root package name */
    public f.d f4609y;

    /* loaded from: classes.dex */
    public static final class UnexpectedDrmSessionException extends IOException {
        public UnexpectedDrmSessionException(Throwable th2) {
            super(th2);
        }
    }

    /* loaded from: classes.dex */
    public interface a {
    }

    /* loaded from: classes.dex */
    public interface b {
    }

    /* loaded from: classes.dex */
    public class c extends Handler {

        /* renamed from: a, reason: collision with root package name */
        public boolean f4610a;

        public c(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00a2 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00a3  */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void handleMessage(Message message) {
            Exception exc;
            IOException unexpectedDrmSessionException;
            d dVar = (d) message.obj;
            boolean z10 = true;
            try {
                int i10 = message.what;
                if (i10 != 0) {
                    if (i10 == 1) {
                        DefaultDrmSession defaultDrmSession = DefaultDrmSession.this;
                        exc = ((h) defaultDrmSession.f4597l).a(defaultDrmSession.f4598m, (f.a) dVar.f4614c);
                    } else {
                        throw new RuntimeException();
                    }
                } else {
                    exc = ((h) DefaultDrmSession.this.f4597l).c((f.d) dVar.f4614c);
                }
            } catch (MediaDrmCallbackException e10) {
                d dVar2 = (d) message.obj;
                if (dVar2.f4613b) {
                    int i11 = dVar2.f4615d + 1;
                    dVar2.f4615d = i11;
                    if (i11 <= DefaultDrmSession.this.f4595j.b(3)) {
                        SystemClock.elapsedRealtime();
                        SystemClock.elapsedRealtime();
                        if (e10.getCause() instanceof IOException) {
                            unexpectedDrmSessionException = (IOException) e10.getCause();
                        } else {
                            unexpectedDrmSessionException = new UnexpectedDrmSessionException(e10.getCause());
                        }
                        long a10 = DefaultDrmSession.this.f4595j.a(new b.c(unexpectedDrmSessionException, dVar2.f4615d));
                        if (a10 != -9223372036854775807L) {
                            synchronized (this) {
                                if (!this.f4610a) {
                                    sendMessageDelayed(Message.obtain(message), a10);
                                    if (!z10) {
                                        return;
                                    } else {
                                        exc = e10;
                                    }
                                }
                            }
                        }
                    }
                }
                z10 = false;
                if (!z10) {
                }
            } catch (Exception e11) {
                k.g("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e11);
                exc = e11;
            }
            androidx.media3.exoplayer.upstream.b bVar = DefaultDrmSession.this.f4595j;
            long j10 = dVar.f4612a;
            bVar.getClass();
            synchronized (this) {
                if (!this.f4610a) {
                    DefaultDrmSession.this.f4600o.obtainMessage(message.what, Pair.create(dVar.f4614c, exc)).sendToTarget();
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        public final long f4612a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f4613b;

        /* renamed from: c, reason: collision with root package name */
        public final Object f4614c;

        /* renamed from: d, reason: collision with root package name */
        public int f4615d;

        public d(long j10, boolean z10, long j11, Object obj) {
            this.f4612a = j10;
            this.f4613b = z10;
            this.f4614c = obj;
        }
    }

    /* loaded from: classes.dex */
    public class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Set<b.a> set;
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i10 = message.what;
            if (i10 != 0) {
                if (i10 == 1) {
                    DefaultDrmSession defaultDrmSession = DefaultDrmSession.this;
                    if (obj == defaultDrmSession.f4608x && defaultDrmSession.k()) {
                        defaultDrmSession.f4608x = null;
                        if (obj2 instanceof Exception) {
                            defaultDrmSession.m((Exception) obj2, false);
                            return;
                        }
                        try {
                            byte[] bArr = (byte[]) obj2;
                            if (defaultDrmSession.f4591e == 3) {
                                f fVar = defaultDrmSession.f4588b;
                                byte[] bArr2 = defaultDrmSession.f4607w;
                                int i11 = y.f11361a;
                                fVar.j(bArr2, bArr);
                                defaultDrmSession.i(new a2.d(8));
                                return;
                            }
                            byte[] j10 = defaultDrmSession.f4588b.j(defaultDrmSession.f4606v, bArr);
                            int i12 = defaultDrmSession.f4591e;
                            if ((i12 == 2 || (i12 == 0 && defaultDrmSession.f4607w != null)) && j10 != null && j10.length != 0) {
                                defaultDrmSession.f4607w = j10;
                            }
                            defaultDrmSession.f4601p = 4;
                            d2.f<b.a> fVar2 = defaultDrmSession.f4594i;
                            synchronized (fVar2.f11305a) {
                                set = fVar2.f11307c;
                            }
                            Iterator<b.a> it = set.iterator();
                            while (it.hasNext()) {
                                it.next().a();
                            }
                            return;
                        } catch (Exception e10) {
                            defaultDrmSession.m(e10, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            DefaultDrmSession defaultDrmSession2 = DefaultDrmSession.this;
            if (obj == defaultDrmSession2.f4609y) {
                if (defaultDrmSession2.f4601p == 2 || defaultDrmSession2.k()) {
                    defaultDrmSession2.f4609y = null;
                    boolean z10 = obj2 instanceof Exception;
                    a aVar = defaultDrmSession2.f4589c;
                    if (z10) {
                        ((DefaultDrmSessionManager.d) aVar).a((Exception) obj2, false);
                        return;
                    }
                    try {
                        defaultDrmSession2.f4588b.k((byte[]) obj2);
                        DefaultDrmSessionManager.d dVar = (DefaultDrmSessionManager.d) aVar;
                        dVar.f4646b = null;
                        HashSet hashSet = dVar.f4645a;
                        t q10 = t.q(hashSet);
                        hashSet.clear();
                        t.b listIterator = q10.listIterator(0);
                        while (listIterator.hasNext()) {
                            DefaultDrmSession defaultDrmSession3 = (DefaultDrmSession) listIterator.next();
                            if (defaultDrmSession3.n()) {
                                defaultDrmSession3.j(true);
                            }
                        }
                    } catch (Exception e11) {
                        ((DefaultDrmSessionManager.d) aVar).a(e11, true);
                    }
                }
            }
        }
    }

    public DefaultDrmSession(UUID uuid, f fVar, DefaultDrmSessionManager.d dVar, DefaultDrmSessionManager.e eVar, List list, int i10, boolean z10, boolean z11, byte[] bArr, HashMap hashMap, i iVar, Looper looper, androidx.media3.exoplayer.upstream.b bVar, i0 i0Var) {
        if (i10 == 1 || i10 == 3) {
            bArr.getClass();
        }
        this.f4598m = uuid;
        this.f4589c = dVar;
        this.f4590d = eVar;
        this.f4588b = fVar;
        this.f4591e = i10;
        this.f4592f = z10;
        this.f4593g = z11;
        if (bArr != null) {
            this.f4607w = bArr;
            this.f4587a = null;
        } else {
            list.getClass();
            this.f4587a = Collections.unmodifiableList(list);
        }
        this.h = hashMap;
        this.f4597l = iVar;
        this.f4594i = new d2.f<>();
        this.f4595j = bVar;
        this.f4596k = i0Var;
        this.f4601p = 2;
        this.f4599n = looper;
        this.f4600o = new e(looper);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final void a(b.a aVar) {
        int i10;
        q();
        boolean z10 = false;
        if (this.f4602q < 0) {
            k.c("DefaultDrmSession", "Session reference count less than zero: " + this.f4602q);
            this.f4602q = 0;
        }
        if (aVar != null) {
            d2.f<b.a> fVar = this.f4594i;
            synchronized (fVar.f11305a) {
                ArrayList arrayList = new ArrayList(fVar.f11308d);
                arrayList.add(aVar);
                fVar.f11308d = Collections.unmodifiableList(arrayList);
                Integer num = (Integer) fVar.f11306b.get(aVar);
                if (num == null) {
                    HashSet hashSet = new HashSet(fVar.f11307c);
                    hashSet.add(aVar);
                    fVar.f11307c = Collections.unmodifiableSet(hashSet);
                }
                HashMap hashMap = fVar.f11306b;
                if (num != null) {
                    i10 = num.intValue() + 1;
                } else {
                    i10 = 1;
                }
                hashMap.put(aVar, Integer.valueOf(i10));
            }
        }
        int i11 = this.f4602q + 1;
        this.f4602q = i11;
        if (i11 == 1) {
            if (this.f4601p == 2) {
                z10 = true;
            }
            ac.g.i(z10);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f4603r = handlerThread;
            handlerThread.start();
            this.f4604s = new c(this.f4603r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (aVar != null && k() && this.f4594i.a(aVar) == 1) {
            aVar.d(this.f4601p);
        }
        DefaultDrmSessionManager defaultDrmSessionManager = DefaultDrmSessionManager.this;
        if (defaultDrmSessionManager.f4626l != -9223372036854775807L) {
            defaultDrmSessionManager.f4629o.remove(this);
            Handler handler = defaultDrmSessionManager.u;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final UUID b() {
        q();
        return this.f4598m;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final boolean c() {
        q();
        return this.f4592f;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final void d(b.a aVar) {
        q();
        int i10 = this.f4602q;
        if (i10 <= 0) {
            k.c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i11 = i10 - 1;
        this.f4602q = i11;
        if (i11 == 0) {
            this.f4601p = 0;
            e eVar = this.f4600o;
            int i12 = y.f11361a;
            eVar.removeCallbacksAndMessages(null);
            c cVar = this.f4604s;
            synchronized (cVar) {
                cVar.removeCallbacksAndMessages(null);
                cVar.f4610a = true;
            }
            this.f4604s = null;
            this.f4603r.quit();
            this.f4603r = null;
            this.f4605t = null;
            this.u = null;
            this.f4608x = null;
            this.f4609y = null;
            byte[] bArr = this.f4606v;
            if (bArr != null) {
                this.f4588b.h(bArr);
                this.f4606v = null;
            }
        }
        if (aVar != null) {
            d2.f<b.a> fVar = this.f4594i;
            synchronized (fVar.f11305a) {
                Integer num = (Integer) fVar.f11306b.get(aVar);
                if (num != null) {
                    ArrayList arrayList = new ArrayList(fVar.f11308d);
                    arrayList.remove(aVar);
                    fVar.f11308d = Collections.unmodifiableList(arrayList);
                    if (num.intValue() == 1) {
                        fVar.f11306b.remove(aVar);
                        HashSet hashSet = new HashSet(fVar.f11307c);
                        hashSet.remove(aVar);
                        fVar.f11307c = Collections.unmodifiableSet(hashSet);
                    } else {
                        fVar.f11306b.put(aVar, Integer.valueOf(num.intValue() - 1));
                    }
                }
            }
            if (this.f4594i.a(aVar) == 0) {
                aVar.f();
            }
        }
        b bVar = this.f4590d;
        int i13 = this.f4602q;
        DefaultDrmSessionManager defaultDrmSessionManager = DefaultDrmSessionManager.this;
        if (i13 == 1 && defaultDrmSessionManager.f4630p > 0 && defaultDrmSessionManager.f4626l != -9223372036854775807L) {
            defaultDrmSessionManager.f4629o.add(this);
            Handler handler = defaultDrmSessionManager.u;
            handler.getClass();
            handler.postAtTime(new n(this, 3), this, SystemClock.uptimeMillis() + defaultDrmSessionManager.f4626l);
        } else if (i13 == 0) {
            defaultDrmSessionManager.f4627m.remove(this);
            if (defaultDrmSessionManager.f4632r == this) {
                defaultDrmSessionManager.f4632r = null;
            }
            if (defaultDrmSessionManager.f4633s == this) {
                defaultDrmSessionManager.f4633s = null;
            }
            DefaultDrmSessionManager.d dVar = defaultDrmSessionManager.f4623i;
            HashSet hashSet2 = dVar.f4645a;
            hashSet2.remove(this);
            if (dVar.f4646b == this) {
                dVar.f4646b = null;
                if (!hashSet2.isEmpty()) {
                    DefaultDrmSession defaultDrmSession = (DefaultDrmSession) hashSet2.iterator().next();
                    dVar.f4646b = defaultDrmSession;
                    f.d c10 = defaultDrmSession.f4588b.c();
                    defaultDrmSession.f4609y = c10;
                    c cVar2 = defaultDrmSession.f4604s;
                    int i14 = y.f11361a;
                    c10.getClass();
                    cVar2.getClass();
                    cVar2.obtainMessage(0, new d(j.f31419b.getAndIncrement(), true, SystemClock.elapsedRealtime(), c10)).sendToTarget();
                }
            }
            if (defaultDrmSessionManager.f4626l != -9223372036854775807L) {
                Handler handler2 = defaultDrmSessionManager.u;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                defaultDrmSessionManager.f4629o.remove(this);
            }
        }
        defaultDrmSessionManager.l();
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final boolean f(String str) {
        q();
        byte[] bArr = this.f4606v;
        ac.g.j(bArr);
        return this.f4588b.n(str, bArr);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final DrmSession.DrmSessionException g() {
        q();
        if (this.f4601p == 1) {
            return this.u;
        }
        return null;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final int getState() {
        q();
        return this.f4601p;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final g2.b h() {
        q();
        return this.f4605t;
    }

    public final void i(d2.e<b.a> eVar) {
        Set<b.a> set;
        d2.f<b.a> fVar = this.f4594i;
        synchronized (fVar.f11305a) {
            set = fVar.f11307c;
        }
        Iterator<b.a> it = set.iterator();
        while (it.hasNext()) {
            eVar.accept(it.next());
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:50|51|52|(6:54|55|56|57|(1:59)|61)|64|55|56|57|(0)|61) */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0096 A[Catch: NumberFormatException -> 0x009a, TRY_LEAVE, TryCatch #2 {NumberFormatException -> 0x009a, blocks: (B:57:0x008e, B:59:0x0096), top: B:56:0x008e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(boolean z10) {
        long j10;
        Pair pair;
        String str;
        String str2;
        long min;
        if (this.f4593g) {
            return;
        }
        byte[] bArr = this.f4606v;
        int i10 = y.f11361a;
        boolean z11 = false;
        f fVar = this.f4588b;
        int i11 = this.f4591e;
        if (i11 != 0 && i11 != 1) {
            if (i11 != 2) {
                if (i11 == 3) {
                    this.f4607w.getClass();
                    this.f4606v.getClass();
                    o(this.f4607w, 3, z10);
                    return;
                }
                return;
            }
            byte[] bArr2 = this.f4607w;
            if (bArr2 != null) {
                try {
                    fVar.g(bArr, bArr2);
                    z11 = true;
                } catch (Exception e10) {
                    l(1, e10);
                }
                if (!z11) {
                    return;
                }
            }
            o(bArr, 2, z10);
            return;
        }
        byte[] bArr3 = this.f4607w;
        if (bArr3 == null) {
            o(bArr, 1, z10);
            return;
        }
        if (this.f4601p != 4) {
            try {
                fVar.g(bArr, bArr3);
                z11 = true;
            } catch (Exception e11) {
                l(1, e11);
            }
            if (!z11) {
                return;
            }
        }
        if (!a2.g.f150d.equals(this.f4598m)) {
            min = Long.MAX_VALUE;
        } else {
            Map<String, String> p10 = p();
            if (p10 == null) {
                pair = null;
            } else {
                long j11 = -9223372036854775807L;
                try {
                    str2 = p10.get("LicenseDurationRemaining");
                } catch (NumberFormatException unused) {
                }
                if (str2 != null) {
                    j10 = Long.parseLong(str2);
                    Long valueOf = Long.valueOf(j10);
                    str = p10.get("PlaybackDurationRemaining");
                    if (str != null) {
                        j11 = Long.parseLong(str);
                    }
                    pair = new Pair(valueOf, Long.valueOf(j11));
                }
                j10 = -9223372036854775807L;
                Long valueOf2 = Long.valueOf(j10);
                str = p10.get("PlaybackDurationRemaining");
                if (str != null) {
                }
                pair = new Pair(valueOf2, Long.valueOf(j11));
            }
            pair.getClass();
            min = Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
        }
        if (i11 == 0 && min <= 60) {
            k.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + min);
            o(bArr, 2, z10);
            return;
        }
        if (min <= 0) {
            l(2, new KeysExpiredException());
        } else {
            this.f4601p = 4;
            i(new a2.c(7));
        }
    }

    public final boolean k() {
        int i10 = this.f4601p;
        if (i10 != 3 && i10 != 4) {
            return false;
        }
        return true;
    }

    public final void l(int i10, Exception exc) {
        int i11;
        Set<b.a> set;
        int i12 = y.f11361a;
        if (i12 >= 21 && m2.e.a(exc)) {
            i11 = m2.e.b(exc);
        } else {
            if (i12 < 23 || !m2.f.a(exc)) {
                if (i12 < 18 || !m2.d.b(exc)) {
                    if (i12 >= 18 && m2.d.a(exc)) {
                        i11 = 6007;
                    } else if (exc instanceof UnsupportedDrmException) {
                        i11 = 6001;
                    } else if (exc instanceof DefaultDrmSessionManager.MissingSchemeDataException) {
                        i11 = 6003;
                    } else if (exc instanceof KeysExpiredException) {
                        i11 = 6008;
                    } else if (i10 != 1) {
                        if (i10 == 2) {
                            i11 = 6004;
                        } else if (i10 != 3) {
                            throw new IllegalArgumentException();
                        }
                    }
                }
                i11 = 6002;
            }
            i11 = 6006;
        }
        this.u = new DrmSession.DrmSessionException(i11, exc);
        k.d("DefaultDrmSession", "DRM session error", exc);
        d2.f<b.a> fVar = this.f4594i;
        synchronized (fVar.f11305a) {
            set = fVar.f11307c;
        }
        Iterator<b.a> it = set.iterator();
        while (it.hasNext()) {
            it.next().e(exc);
        }
        if (this.f4601p != 4) {
            this.f4601p = 1;
        }
    }

    public final void m(Exception exc, boolean z10) {
        int i10;
        if (exc instanceof NotProvisionedException) {
            DefaultDrmSessionManager.d dVar = (DefaultDrmSessionManager.d) this.f4589c;
            dVar.f4645a.add(this);
            if (dVar.f4646b == null) {
                dVar.f4646b = this;
                f.d c10 = this.f4588b.c();
                this.f4609y = c10;
                c cVar = this.f4604s;
                int i11 = y.f11361a;
                c10.getClass();
                cVar.getClass();
                cVar.obtainMessage(0, new d(j.f31419b.getAndIncrement(), true, SystemClock.elapsedRealtime(), c10)).sendToTarget();
                return;
            }
            return;
        }
        if (z10) {
            i10 = 1;
        } else {
            i10 = 2;
        }
        l(i10, exc);
    }

    public final boolean n() {
        Set<b.a> set;
        if (k()) {
            return true;
        }
        try {
            byte[] f10 = this.f4588b.f();
            this.f4606v = f10;
            this.f4588b.d(f10, this.f4596k);
            this.f4605t = this.f4588b.e(this.f4606v);
            this.f4601p = 3;
            d2.f<b.a> fVar = this.f4594i;
            synchronized (fVar.f11305a) {
                set = fVar.f11307c;
            }
            Iterator<b.a> it = set.iterator();
            while (it.hasNext()) {
                it.next().d(3);
            }
            this.f4606v.getClass();
            return true;
        } catch (NotProvisionedException unused) {
            DefaultDrmSessionManager.d dVar = (DefaultDrmSessionManager.d) this.f4589c;
            dVar.f4645a.add(this);
            if (dVar.f4646b == null) {
                dVar.f4646b = this;
                f.d c10 = this.f4588b.c();
                this.f4609y = c10;
                c cVar = this.f4604s;
                int i10 = y.f11361a;
                c10.getClass();
                cVar.getClass();
                cVar.obtainMessage(0, new d(j.f31419b.getAndIncrement(), true, SystemClock.elapsedRealtime(), c10)).sendToTarget();
            }
            return false;
        } catch (Exception e10) {
            l(1, e10);
            return false;
        }
    }

    public final void o(byte[] bArr, int i10, boolean z10) {
        try {
            f.a l10 = this.f4588b.l(bArr, this.f4587a, i10, this.h);
            this.f4608x = l10;
            c cVar = this.f4604s;
            int i11 = y.f11361a;
            l10.getClass();
            cVar.getClass();
            cVar.obtainMessage(1, new d(j.f31419b.getAndIncrement(), z10, SystemClock.elapsedRealtime(), l10)).sendToTarget();
        } catch (Exception e10) {
            m(e10, true);
        }
    }

    public final Map<String, String> p() {
        q();
        byte[] bArr = this.f4606v;
        if (bArr == null) {
            return null;
        }
        return this.f4588b.b(bArr);
    }

    public final void q() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.f4599n;
        if (currentThread != looper.getThread()) {
            k.g("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
