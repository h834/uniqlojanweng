package ag;

import android.os.Bundle;
import com.google.firebase.inappmessaging.model.MessageType;
import java.util.HashMap;
import java.util.concurrent.Executor;
import qf.a;
import qf.b;
import qf.p;

/* compiled from: MetricsLoggerClient.java */
/* loaded from: classes2.dex */
public final class g0 {
    public static final HashMap h;

    /* renamed from: i, reason: collision with root package name */
    public static final HashMap f881i;

    /* renamed from: a, reason: collision with root package name */
    public final b f882a;

    /* renamed from: b, reason: collision with root package name */
    public final fe.f f883b;

    /* renamed from: c, reason: collision with root package name */
    public final gg.c f884c;

    /* renamed from: d, reason: collision with root package name */
    public final dg.a f885d;

    /* renamed from: e, reason: collision with root package name */
    public final je.a f886e;

    /* renamed from: f, reason: collision with root package name */
    public final i f887f;

    /* renamed from: g, reason: collision with root package name */
    @me.b
    public final Executor f888g;

    /* compiled from: MetricsLoggerClient.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f889a;

        static {
            int[] iArr = new int[MessageType.values().length];
            f889a = iArr;
            try {
                iArr[MessageType.CARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f889a[MessageType.MODAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f889a[MessageType.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f889a[MessageType.IMAGE_ONLY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: MetricsLoggerClient.java */
    /* loaded from: classes2.dex */
    public interface b {
    }

    static {
        HashMap hashMap = new HashMap();
        h = hashMap;
        HashMap hashMap2 = new HashMap();
        f881i = hashMap2;
        hashMap.put(p.b.UNSPECIFIED_RENDER_ERROR, qf.a0.UNSPECIFIED_RENDER_ERROR);
        hashMap.put(p.b.IMAGE_FETCH_ERROR, qf.a0.IMAGE_FETCH_ERROR);
        hashMap.put(p.b.IMAGE_DISPLAY_ERROR, qf.a0.IMAGE_DISPLAY_ERROR);
        hashMap.put(p.b.IMAGE_UNSUPPORTED_FORMAT, qf.a0.IMAGE_UNSUPPORTED_FORMAT);
        hashMap2.put(p.a.AUTO, qf.i.AUTO);
        hashMap2.put(p.a.CLICK, qf.i.CLICK);
        hashMap2.put(p.a.SWIPE, qf.i.SWIPE);
        hashMap2.put(p.a.UNKNOWN_DISMISS_TYPE, qf.i.UNKNOWN_DISMISS_TYPE);
    }

    public g0(a1.g gVar, je.a aVar, fe.f fVar, gg.c cVar, dg.a aVar2, i iVar, @me.b Executor executor) {
        this.f882a = gVar;
        this.f886e = aVar;
        this.f883b = fVar;
        this.f884c = cVar;
        this.f885d = aVar2;
        this.f887f = iVar;
        this.f888g = executor;
    }

    public static boolean b(eg.a aVar) {
        String str;
        if (aVar != null && (str = aVar.f12911a) != null && !str.isEmpty()) {
            return true;
        }
        return false;
    }

    public final a.b a(eg.i iVar, String str) {
        a.b O = qf.a.O();
        O.s();
        qf.a.L((qf.a) O.f10483b);
        fe.f fVar = this.f883b;
        fVar.a();
        fe.h hVar = fVar.f13784c;
        String str2 = hVar.f13798e;
        O.s();
        qf.a.K((qf.a) O.f10483b, str2);
        String str3 = iVar.f12938b.f12924a;
        O.s();
        qf.a.M((qf.a) O.f10483b, str3);
        b.C0385b I = qf.b.I();
        fVar.a();
        String str4 = hVar.f13795b;
        I.s();
        qf.b.G((qf.b) I.f10483b, str4);
        I.s();
        qf.b.H((qf.b) I.f10483b, str);
        O.s();
        qf.a.N((qf.a) O.f10483b, I.q());
        long a10 = this.f885d.a();
        O.s();
        qf.a.G((qf.a) O.f10483b, a10);
        return O;
    }

    public final void c(eg.i iVar, String str, boolean z10) {
        eg.e eVar = iVar.f12938b;
        String str2 = eVar.f12924a;
        Bundle bundle = new Bundle();
        bundle.putString("_nmid", str2);
        bundle.putString("_nmn", eVar.f12925b);
        try {
            bundle.putInt("_ndt", (int) (this.f885d.a() / 1000));
        } catch (NumberFormatException e10) {
            mp.t.F("Error while parsing use_device_time in FIAM event: " + e10.getMessage());
        }
        mp.t.z("Sending event=" + str + " params=" + bundle);
        je.a aVar = this.f886e;
        if (aVar != null) {
            aVar.c("fiam", str, bundle);
            if (z10) {
                aVar.a("fiam:" + str2, "fiam");
                return;
            }
            return;
        }
        mp.t.F("Unable to log event: analytics library is missing");
    }
}
