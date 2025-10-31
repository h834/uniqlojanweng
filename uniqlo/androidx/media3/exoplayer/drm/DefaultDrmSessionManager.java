package androidx.media3.exoplayer.drm;

import a2.n;
import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.activity.l;
import androidx.media3.common.g;
import androidx.media3.exoplayer.drm.DefaultDrmSession;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.b;
import androidx.media3.exoplayer.drm.c;
import androidx.media3.exoplayer.drm.f;
import d2.k;
import d2.y;
import i2.i0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import xd.n0;
import xd.t;
import xd.x;

/* loaded from: classes.dex */
public final class DefaultDrmSessionManager implements androidx.media3.exoplayer.drm.c {

    /* renamed from: b, reason: collision with root package name */
    public final UUID f4617b;

    /* renamed from: c, reason: collision with root package name */
    public final f.c f4618c;

    /* renamed from: d, reason: collision with root package name */
    public final i f4619d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap<String, String> f4620e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f4621f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f4622g;
    public final boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final d f4623i;

    /* renamed from: j, reason: collision with root package name */
    public final androidx.media3.exoplayer.upstream.b f4624j;

    /* renamed from: k, reason: collision with root package name */
    public final e f4625k;

    /* renamed from: l, reason: collision with root package name */
    public final long f4626l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f4627m;

    /* renamed from: n, reason: collision with root package name */
    public final Set<c> f4628n;

    /* renamed from: o, reason: collision with root package name */
    public final Set<DefaultDrmSession> f4629o;

    /* renamed from: p, reason: collision with root package name */
    public int f4630p;

    /* renamed from: q, reason: collision with root package name */
    public f f4631q;

    /* renamed from: r, reason: collision with root package name */
    public DefaultDrmSession f4632r;

    /* renamed from: s, reason: collision with root package name */
    public DefaultDrmSession f4633s;

    /* renamed from: t, reason: collision with root package name */
    public Looper f4634t;
    public Handler u;

    /* renamed from: v, reason: collision with root package name */
    public int f4635v;

    /* renamed from: w, reason: collision with root package name */
    public byte[] f4636w;

    /* renamed from: x, reason: collision with root package name */
    public i0 f4637x;

    /* renamed from: y, reason: collision with root package name */
    public volatile b f4638y;

    /* loaded from: classes.dex */
    public static final class MissingSchemeDataException extends Exception {
        public MissingSchemeDataException(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    /* loaded from: classes.dex */
    public class a implements f.b {
        public a() {
        }
    }

    /* loaded from: classes.dex */
    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            Iterator it = DefaultDrmSessionManager.this.f4627m.iterator();
            while (it.hasNext()) {
                DefaultDrmSession defaultDrmSession = (DefaultDrmSession) it.next();
                defaultDrmSession.q();
                if (Arrays.equals(defaultDrmSession.f4606v, bArr)) {
                    if (message.what == 2 && defaultDrmSession.f4591e == 0 && defaultDrmSession.f4601p == 4) {
                        int i10 = y.f11361a;
                        defaultDrmSession.j(false);
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public class c implements c.b {

        /* renamed from: a, reason: collision with root package name */
        public final b.a f4641a;

        /* renamed from: b, reason: collision with root package name */
        public DrmSession f4642b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f4643c;

        public c(b.a aVar) {
            this.f4641a = aVar;
        }

        @Override // androidx.media3.exoplayer.drm.c.b
        public final void a() {
            Handler handler = DefaultDrmSessionManager.this.u;
            handler.getClass();
            y.O(handler, new l(this, 3));
        }
    }

    /* loaded from: classes.dex */
    public class d implements DefaultDrmSession.a {

        /* renamed from: a, reason: collision with root package name */
        public final HashSet f4645a = new HashSet();

        /* renamed from: b, reason: collision with root package name */
        public DefaultDrmSession f4646b;

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(Exception exc, boolean z10) {
            int i10;
            this.f4646b = null;
            HashSet hashSet = this.f4645a;
            t q10 = t.q(hashSet);
            hashSet.clear();
            t.b listIterator = q10.listIterator(0);
            while (listIterator.hasNext()) {
                DefaultDrmSession defaultDrmSession = (DefaultDrmSession) listIterator.next();
                defaultDrmSession.getClass();
                if (z10) {
                    i10 = 1;
                } else {
                    i10 = 3;
                }
                defaultDrmSession.l(i10, exc);
            }
        }
    }

    /* loaded from: classes.dex */
    public class e implements DefaultDrmSession.b {
        public e() {
        }
    }

    public DefaultDrmSessionManager(UUID uuid, f.c cVar, h hVar, HashMap hashMap, boolean z10, int[] iArr, boolean z11, androidx.media3.exoplayer.upstream.a aVar, long j10) {
        uuid.getClass();
        ac.g.b("Use C.CLEARKEY_UUID instead", !a2.g.f148b.equals(uuid));
        this.f4617b = uuid;
        this.f4618c = cVar;
        this.f4619d = hVar;
        this.f4620e = hashMap;
        this.f4621f = z10;
        this.f4622g = iArr;
        this.h = z11;
        this.f4624j = aVar;
        this.f4623i = new d();
        this.f4625k = new e();
        this.f4635v = 0;
        this.f4627m = new ArrayList();
        this.f4628n = Collections.newSetFromMap(new IdentityHashMap());
        this.f4629o = Collections.newSetFromMap(new IdentityHashMap());
        this.f4626l = j10;
    }

    public static boolean h(DefaultDrmSession defaultDrmSession) {
        defaultDrmSession.q();
        if (defaultDrmSession.f4601p == 1) {
            if (y.f11361a < 19) {
                return true;
            }
            DrmSession.DrmSessionException g4 = defaultDrmSession.g();
            g4.getClass();
            if (g4.getCause() instanceof ResourceBusyException) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList k(androidx.media3.common.g gVar, UUID uuid, boolean z10) {
        boolean z11;
        ArrayList arrayList = new ArrayList(gVar.f3931d);
        for (int i10 = 0; i10 < gVar.f3931d; i10++) {
            g.b bVar = gVar.f3928a[i10];
            if (!bVar.a(uuid) && (!a2.g.f149c.equals(uuid) || !bVar.a(a2.g.f148b))) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z11 && (bVar.f3936e != null || z10)) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    @Override // androidx.media3.exoplayer.drm.c
    public final void a() {
        m(true);
        int i10 = this.f4630p - 1;
        this.f4630p = i10;
        if (i10 != 0) {
            return;
        }
        if (this.f4626l != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.f4627m);
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((DefaultDrmSession) arrayList.get(i11)).d(null);
            }
        }
        Iterator it = x.r(this.f4628n).iterator();
        while (it.hasNext()) {
            ((c) it.next()).a();
        }
        l();
    }

    @Override // androidx.media3.exoplayer.drm.c
    public final void b(Looper looper, i0 i0Var) {
        boolean z10;
        synchronized (this) {
            Looper looper2 = this.f4634t;
            if (looper2 == null) {
                this.f4634t = looper;
                this.u = new Handler(looper);
            } else {
                if (looper2 == looper) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                ac.g.i(z10);
                this.u.getClass();
            }
        }
        this.f4637x = i0Var;
    }

    @Override // androidx.media3.exoplayer.drm.c
    public final DrmSession c(b.a aVar, androidx.media3.common.i iVar) {
        boolean z10 = false;
        m(false);
        if (this.f4630p > 0) {
            z10 = true;
        }
        ac.g.i(z10);
        ac.g.j(this.f4634t);
        return g(this.f4634t, aVar, iVar, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    @Override // androidx.media3.exoplayer.drm.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(androidx.media3.common.i iVar) {
        boolean z10 = false;
        m(false);
        f fVar = this.f4631q;
        fVar.getClass();
        int m4 = fVar.m();
        androidx.media3.common.g gVar = iVar.f3975w;
        if (gVar == null) {
            int i10 = n.i(iVar.f3973t);
            int i11 = 0;
            while (true) {
                int[] iArr = this.f4622g;
                if (i11 < iArr.length) {
                    if (iArr[i11] == i10) {
                        break;
                    }
                    i11++;
                } else {
                    i11 = -1;
                    break;
                }
            }
            if (i11 == -1) {
                return 0;
            }
            return m4;
        }
        if (this.f4636w == null) {
            UUID uuid = this.f4617b;
            if (k(gVar, uuid, true).isEmpty()) {
                if (gVar.f3931d == 1 && gVar.f3928a[0].a(a2.g.f148b)) {
                    k.f("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                if (!z10) {
                    return 1;
                }
                return m4;
            }
            String str = gVar.f3930c;
            if (str != null) {
                if (!"cenc".equals(str)) {
                    if ("cbcs".equals(str)) {
                    }
                    if (!z10) {
                    }
                }
            }
        }
        z10 = true;
        if (!z10) {
        }
    }

    @Override // androidx.media3.exoplayer.drm.c
    public final void e() {
        m(true);
        int i10 = this.f4630p;
        this.f4630p = i10 + 1;
        if (i10 != 0) {
            return;
        }
        if (this.f4631q == null) {
            f c10 = this.f4618c.c(this.f4617b);
            this.f4631q = c10;
            c10.i(new a());
        } else if (this.f4626l != -9223372036854775807L) {
            int i11 = 0;
            while (true) {
                ArrayList arrayList = this.f4627m;
                if (i11 < arrayList.size()) {
                    ((DefaultDrmSession) arrayList.get(i11)).a(null);
                    i11++;
                } else {
                    return;
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.drm.c
    public final c.b f(b.a aVar, androidx.media3.common.i iVar) {
        boolean z10;
        int i10 = 0;
        if (this.f4630p > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.i(z10);
        ac.g.j(this.f4634t);
        c cVar = new c(aVar);
        Handler handler = this.u;
        handler.getClass();
        handler.post(new m2.a(i10, cVar, iVar));
        return cVar;
    }

    public final DrmSession g(Looper looper, b.a aVar, androidx.media3.common.i iVar, boolean z10) {
        ArrayList arrayList;
        boolean z11;
        if (this.f4638y == null) {
            this.f4638y = new b(looper);
        }
        androidx.media3.common.g gVar = iVar.f3975w;
        int i10 = 0;
        DefaultDrmSession defaultDrmSession = null;
        if (gVar == null) {
            int i11 = n.i(iVar.f3973t);
            f fVar = this.f4631q;
            fVar.getClass();
            if (fVar.m() == 2 && m2.g.f23055d) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                return null;
            }
            int[] iArr = this.f4622g;
            while (true) {
                if (i10 < iArr.length) {
                    if (iArr[i10] == i11) {
                        break;
                    }
                    i10++;
                } else {
                    i10 = -1;
                    break;
                }
            }
            if (i10 == -1 || fVar.m() == 1) {
                return null;
            }
            DefaultDrmSession defaultDrmSession2 = this.f4632r;
            if (defaultDrmSession2 == null) {
                t.b bVar = t.f35504b;
                DefaultDrmSession j10 = j(n0.f35468e, true, null, z10);
                this.f4627m.add(j10);
                this.f4632r = j10;
            } else {
                defaultDrmSession2.a(null);
            }
            return this.f4632r;
        }
        if (this.f4636w == null) {
            arrayList = k(gVar, this.f4617b, false);
            if (arrayList.isEmpty()) {
                MissingSchemeDataException missingSchemeDataException = new MissingSchemeDataException(this.f4617b);
                k.d("DefaultDrmSessionMgr", "DRM error", missingSchemeDataException);
                if (aVar != null) {
                    aVar.e(missingSchemeDataException);
                }
                return new androidx.media3.exoplayer.drm.e(new DrmSession.DrmSessionException(6003, missingSchemeDataException));
            }
        } else {
            arrayList = null;
        }
        if (!this.f4621f) {
            defaultDrmSession = this.f4633s;
        } else {
            Iterator it = this.f4627m.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                DefaultDrmSession defaultDrmSession3 = (DefaultDrmSession) it.next();
                if (y.a(defaultDrmSession3.f4587a, arrayList)) {
                    defaultDrmSession = defaultDrmSession3;
                    break;
                }
            }
        }
        if (defaultDrmSession == null) {
            defaultDrmSession = j(arrayList, false, aVar, z10);
            if (!this.f4621f) {
                this.f4633s = defaultDrmSession;
            }
            this.f4627m.add(defaultDrmSession);
        } else {
            defaultDrmSession.a(aVar);
        }
        return defaultDrmSession;
    }

    public final DefaultDrmSession i(List<g.b> list, boolean z10, b.a aVar) {
        this.f4631q.getClass();
        boolean z11 = this.h | z10;
        UUID uuid = this.f4617b;
        f fVar = this.f4631q;
        d dVar = this.f4623i;
        e eVar = this.f4625k;
        int i10 = this.f4635v;
        byte[] bArr = this.f4636w;
        HashMap<String, String> hashMap = this.f4620e;
        i iVar = this.f4619d;
        Looper looper = this.f4634t;
        looper.getClass();
        androidx.media3.exoplayer.upstream.b bVar = this.f4624j;
        i0 i0Var = this.f4637x;
        i0Var.getClass();
        DefaultDrmSession defaultDrmSession = new DefaultDrmSession(uuid, fVar, dVar, eVar, list, i10, z11, z10, bArr, hashMap, iVar, looper, bVar, i0Var);
        defaultDrmSession.a(aVar);
        if (this.f4626l != -9223372036854775807L) {
            defaultDrmSession.a(null);
        }
        return defaultDrmSession;
    }

    public final DefaultDrmSession j(List<g.b> list, boolean z10, b.a aVar, boolean z11) {
        DefaultDrmSession i10 = i(list, z10, aVar);
        boolean h = h(i10);
        long j10 = this.f4626l;
        Set<DefaultDrmSession> set = this.f4629o;
        if (h && !set.isEmpty()) {
            Iterator it = x.r(set).iterator();
            while (it.hasNext()) {
                ((DrmSession) it.next()).d(null);
            }
            i10.d(aVar);
            if (j10 != -9223372036854775807L) {
                i10.d(null);
            }
            i10 = i(list, z10, aVar);
        }
        if (h(i10) && z11) {
            Set<c> set2 = this.f4628n;
            if (!set2.isEmpty()) {
                Iterator it2 = x.r(set2).iterator();
                while (it2.hasNext()) {
                    ((c) it2.next()).a();
                }
                if (!set.isEmpty()) {
                    Iterator it3 = x.r(set).iterator();
                    while (it3.hasNext()) {
                        ((DrmSession) it3.next()).d(null);
                    }
                }
                i10.d(aVar);
                if (j10 != -9223372036854775807L) {
                    i10.d(null);
                }
                return i(list, z10, aVar);
            }
            return i10;
        }
        return i10;
    }

    public final void l() {
        if (this.f4631q != null && this.f4630p == 0 && this.f4627m.isEmpty() && this.f4628n.isEmpty()) {
            f fVar = this.f4631q;
            fVar.getClass();
            fVar.a();
            this.f4631q = null;
        }
    }

    public final void m(boolean z10) {
        if (z10 && this.f4634t == null) {
            k.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.f4634t;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            k.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f4634t.getThread().getName(), new IllegalStateException());
        }
    }
}
