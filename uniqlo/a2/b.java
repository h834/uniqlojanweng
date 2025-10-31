package a2;

import ag.b0;
import ag.x;
import android.database.Cursor;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.JsonReader;
import android.util.Log;
import androidx.media3.common.a;
import androidx.media3.common.d;
import androidx.media3.common.k;
import androidx.media3.common.p;
import androidx.media3.common.q;
import androidx.media3.common.r;
import androidx.media3.common.t;
import androidx.media3.common.u;
import androidx.media3.common.x;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.ExoTimeoutException;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import bf.a;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.perf.FirebasePerfRegistrar;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import d2.j;
import d2.y;
import ea.j;
import ea.s;
import h2.d0;
import java.util.ArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import la.p;
import mp.t;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements d.a, j.a, j.b, MediaCodecUtil.e, q.a, p.a, a.InterfaceC0075a, fq.d, ba.g, Continuation, OnFailureListener, fq.b, re.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f142a;

    public /* synthetic */ b(int i10) {
        this.f142a = i10;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.e
    public int a(Object obj) {
        Pattern pattern = MediaCodecUtil.f4842a;
        String str = ((androidx.media3.exoplayer.mediacodec.d) obj).f4863a;
        if (!str.startsWith("OMX.google") && !str.startsWith("c2.android")) {
            if (y.f11361a < 26 && str.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                return -1;
            }
            return 0;
        }
        return 1;
    }

    @Override // fq.b
    public void accept(Object obj) {
        switch (this.f142a) {
            case 0:
                Log.e("FIAM.Headless", "Impression store write failure");
                return;
            case 1:
                t.F("Impressions store read fail: " + ((Throwable) obj).getMessage());
                return;
            default:
                t.F("Service fetch error: " + ((Throwable) obj).getMessage());
                return;
        }
    }

    @Override // q.a, la.p.a, fq.c, ba.g
    public Object apply(Object obj) {
        byte[] decode;
        switch (this.f142a) {
            case 11:
                ba.c cVar = la.p.f22380f;
                throw new SynchronizationException("Timed out while trying to open db.", (Throwable) obj);
            case 12:
                Cursor cursor = (Cursor) obj;
                ba.c cVar2 = la.p.f22380f;
                ArrayList arrayList = new ArrayList();
                while (cursor.moveToNext()) {
                    j.a a10 = s.a();
                    a10.b(cursor.getString(1));
                    a10.c(oa.a.b(cursor.getInt(2)));
                    String string = cursor.getString(3);
                    if (string == null) {
                        decode = null;
                    } else {
                        decode = Base64.decode(string, 0);
                    }
                    a10.f12672b = decode;
                    arrayList.add(a10.a());
                }
                return arrayList;
            case 13:
                Cursor cursor2 = (Cursor) obj;
                ba.c cVar3 = la.p.f22380f;
                if (!cursor2.moveToNext()) {
                    return null;
                }
                return Long.valueOf(cursor2.getLong(0));
            default:
                return (byte[]) obj;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00c2 A[SYNTHETIC] */
    @Override // bf.a.InterfaceC0075a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object c(JsonReader jsonReader) {
        String str = null;
        switch (this.f142a) {
            case 14:
                lf.d dVar = bf.a.f6728a;
                jsonReader.beginObject();
                byte[] bArr = null;
                while (jsonReader.hasNext()) {
                    String nextName = jsonReader.nextName();
                    nextName.getClass();
                    if (!nextName.equals("filename")) {
                        if (!nextName.equals("contents")) {
                            jsonReader.skipValue();
                        } else {
                            bArr = Base64.decode(jsonReader.nextString(), 2);
                            if (bArr == null) {
                                throw new NullPointerException("Null contents");
                            }
                        }
                    } else {
                        str = jsonReader.nextString();
                        if (str == null) {
                            throw new NullPointerException("Null filename");
                        }
                    }
                }
                jsonReader.endObject();
                if (str != null && bArr != null) {
                    return new af.g(str, bArr);
                }
                StringBuilder sb2 = new StringBuilder();
                if (str == null) {
                    sb2.append(" filename");
                }
                if (bArr == null) {
                    sb2.append(" contents");
                }
                throw new IllegalStateException(a0.f.j("Missing required properties:", sb2));
            default:
                lf.d dVar2 = bf.a.f6728a;
                jsonReader.beginObject();
                String str2 = null;
                String str3 = null;
                while (jsonReader.hasNext()) {
                    String nextName2 = jsonReader.nextName();
                    nextName2.getClass();
                    nextName2.hashCode();
                    char c10 = 65535;
                    switch (nextName2.hashCode()) {
                        case -609862170:
                            if (nextName2.equals("libraryName")) {
                                c10 = 0;
                            }
                            switch (c10) {
                                case 0:
                                    str2 = jsonReader.nextString();
                                    if (str2 == null) {
                                        throw new NullPointerException("Null libraryName");
                                    }
                                    break;
                                case 1:
                                    str = jsonReader.nextString();
                                    if (str == null) {
                                        throw new NullPointerException("Null arch");
                                    }
                                    break;
                                case 2:
                                    str3 = jsonReader.nextString();
                                    if (str3 == null) {
                                        throw new NullPointerException("Null buildId");
                                    }
                                    break;
                                default:
                                    jsonReader.skipValue();
                                    break;
                            }
                        case 3002454:
                            if (nextName2.equals("arch")) {
                                c10 = 1;
                            }
                            switch (c10) {
                            }
                            break;
                        case 230943785:
                            if (nextName2.equals("buildId")) {
                                c10 = 2;
                            }
                            switch (c10) {
                            }
                            break;
                        default:
                            switch (c10) {
                            }
                            break;
                    }
                }
                jsonReader.endObject();
                if (str != null && str2 != null && str3 != null) {
                    return new af.d(str, str2, str3);
                }
                StringBuilder sb3 = new StringBuilder();
                if (str == null) {
                    sb3.append(" arch");
                }
                if (str2 == null) {
                    sb3.append(" libraryName");
                }
                if (str3 == null) {
                    sb3.append(" buildId");
                }
                throw new IllegalStateException(a0.f.j("Missing required properties:", sb3));
        }
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean[], java.io.Serializable] */
    @Override // androidx.media3.common.d.a
    public androidx.media3.common.d e(Bundle bundle) {
        a.C0036a[] c0036aArr;
        k.e eVar;
        androidx.media3.common.l lVar;
        k.c cVar;
        k.h hVar;
        androidx.media3.common.k kVar;
        k.e eVar2;
        boolean z10 = true;
        switch (this.f142a) {
            case 0:
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(androidx.media3.common.a.f3874q);
                if (parcelableArrayList == null) {
                    c0036aArr = new a.C0036a[0];
                } else {
                    a.C0036a[] c0036aArr2 = new a.C0036a[parcelableArrayList.size()];
                    for (int i10 = 0; i10 < parcelableArrayList.size(); i10++) {
                        c0036aArr2[i10] = (a.C0036a) a.C0036a.f3891y.e((Bundle) parcelableArrayList.get(i10));
                    }
                    c0036aArr = c0036aArr2;
                }
                return new androidx.media3.common.a(null, c0036aArr, bundle.getLong(androidx.media3.common.a.f3875r, 0L), bundle.getLong(androidx.media3.common.a.f3876s, -9223372036854775807L), bundle.getInt(androidx.media3.common.a.f3877t, 0));
            case 1:
                return new androidx.media3.common.e(bundle.getInt(androidx.media3.common.e.f3915f, -1), bundle.getByteArray(androidx.media3.common.e.f3918q), bundle.getInt(androidx.media3.common.e.f3916i, -1), bundle.getInt(androidx.media3.common.e.f3917p, -1));
            case 2:
                String string = bundle.getString(androidx.media3.common.k.f4009p, "");
                string.getClass();
                Bundle bundle2 = bundle.getBundle(androidx.media3.common.k.f4010q);
                if (bundle2 == null) {
                    eVar = k.e.f4062f;
                } else {
                    eVar = (k.e) k.e.f4068t.e(bundle2);
                }
                k.e eVar3 = eVar;
                Bundle bundle3 = bundle.getBundle(androidx.media3.common.k.f4011r);
                if (bundle3 == null) {
                    lVar = androidx.media3.common.l.Q;
                } else {
                    lVar = (androidx.media3.common.l) androidx.media3.common.l.f4132y0.e(bundle3);
                }
                androidx.media3.common.l lVar2 = lVar;
                Bundle bundle4 = bundle.getBundle(androidx.media3.common.k.f4012s);
                if (bundle4 == null) {
                    cVar = k.c.u;
                } else {
                    cVar = (k.c) k.b.f4037t.e(bundle4);
                }
                k.c cVar2 = cVar;
                Bundle bundle5 = bundle.getBundle(androidx.media3.common.k.f4013t);
                if (bundle5 == null) {
                    hVar = k.h.f4086c;
                } else {
                    hVar = (k.h) k.h.f4090i.e(bundle5);
                }
                return new androidx.media3.common.k(string, cVar2, null, eVar3, lVar2, hVar);
            case 3:
                String str = androidx.media3.common.n.f4176d;
                if (bundle.getInt(q.f4195a, -1) != 1) {
                    z10 = false;
                }
                ac.g.c(z10);
                float f10 = bundle.getFloat(androidx.media3.common.n.f4176d, -1.0f);
                if (f10 == -1.0f) {
                    return new androidx.media3.common.n();
                }
                return new androidx.media3.common.n(f10);
            case 4:
                int i11 = bundle.getInt(q.f4195a, -1);
                if (i11 != 0) {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            if (i11 == 3) {
                                return (q) androidx.media3.common.s.f4204i.e(bundle);
                            }
                            throw new IllegalArgumentException(x.f("Unknown RatingType: ", i11));
                        }
                        return (q) r.f4199i.e(bundle);
                    }
                    return (q) androidx.media3.common.n.f4177e.e(bundle);
                }
                return (q) androidx.media3.common.j.f4005i.e(bundle);
            case 5:
                Bundle bundle6 = bundle.getBundle(t.c.C);
                if (bundle6 != null) {
                    kVar = (androidx.media3.common.k) androidx.media3.common.k.u.e(bundle6);
                } else {
                    kVar = androidx.media3.common.k.f4008i;
                }
                androidx.media3.common.k kVar2 = kVar;
                long j10 = bundle.getLong(t.c.D, -9223372036854775807L);
                long j11 = bundle.getLong(t.c.E, -9223372036854775807L);
                long j12 = bundle.getLong(t.c.F, -9223372036854775807L);
                boolean z11 = bundle.getBoolean(t.c.G, false);
                boolean z12 = bundle.getBoolean(t.c.H, false);
                Bundle bundle7 = bundle.getBundle(t.c.I);
                if (bundle7 != null) {
                    eVar2 = (k.e) k.e.f4068t.e(bundle7);
                } else {
                    eVar2 = null;
                }
                k.e eVar4 = eVar2;
                boolean z13 = bundle.getBoolean(t.c.J, false);
                long j13 = bundle.getLong(t.c.K, 0L);
                long j14 = bundle.getLong(t.c.L, -9223372036854775807L);
                int i12 = bundle.getInt(t.c.M, 0);
                int i13 = bundle.getInt(t.c.N, 0);
                long j15 = bundle.getLong(t.c.O, 0L);
                t.c cVar3 = new t.c();
                cVar3.b(t.c.A, kVar2, null, j10, j11, j12, z11, z12, eVar4, j13, j14, i12, i13, j15);
                cVar3.f4232t = z13;
                return cVar3;
            default:
                String str2 = x.a.f4312f;
                c cVar4 = u.f4239p;
                Bundle bundle8 = bundle.getBundle(x.a.f4312f);
                bundle8.getClass();
                u uVar = (u) cVar4.e(bundle8);
                return new x.a(uVar, bundle.getBoolean(x.a.f4315q, false), (int[]) wd.h.a(bundle.getIntArray(x.a.f4313i), new int[uVar.f4240a]), (boolean[]) wd.h.a(bundle.getBooleanArray(x.a.f4314p), new boolean[uVar.f4240a]));
        }
    }

    @Override // re.d
    public Object g(re.r rVar) {
        switch (this.f142a) {
            case 0:
                re.m<ScheduledExecutorService> mVar = ExecutorsRegistrar.f9877a;
                return se.n.INSTANCE;
            case 1:
                return FirebasePerfRegistrar.a(rVar);
            default:
                return FirebaseSessionsRegistrar.c(rVar);
        }
    }

    @Override // d2.j.b
    public void i(Object obj, androidx.media3.common.h hVar) {
    }

    @Override // d2.j.a
    public void invoke(Object obj) {
        int i10 = d0.f15183l0;
        ((p.c) obj).L(new ExoPlaybackException(2, 1003, new ExoTimeoutException(1)));
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception it) {
        Intrinsics.checkNotNullParameter(it, "it");
        vt.a.f33658a.a("appUpdateInfoTask onFailure " + it, new Object[0]);
    }

    @Override // fq.d
    public boolean test(Object obj) {
        switch (this.f142a) {
            case 16:
                return !((Boolean) obj).booleanValue();
            default:
                b0 b0Var = (b0) obj;
                if (!TextUtils.isEmpty(b0Var.a()) && !TextUtils.isEmpty(b0Var.b().a())) {
                    return true;
                }
                return false;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        Object obj = com.google.firebase.messaging.k.f10029c;
        return 403;
    }
}
