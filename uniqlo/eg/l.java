package eg;

import android.text.TextUtils;
import eg.a;
import qf.s;
import qf.u;
import qf.w;
import qf.z;

/* compiled from: ProtoMarshallerClient.java */
/* loaded from: classes2.dex */
public final class l {

    /* compiled from: ProtoMarshallerClient.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12944a;

        static {
            int[] iArr = new int[w.b.values().length];
            f12944a = iArr;
            try {
                iArr[w.b.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12944a[w.b.IMAGE_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12944a[w.b.MODAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12944a[w.b.CARD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static a.C0177a a(s sVar) {
        a.C0177a c0177a = new a.C0177a();
        if (!TextUtils.isEmpty(sVar.G())) {
            String G = sVar.G();
            if (!TextUtils.isEmpty(G)) {
                c0177a.f12913a = G;
            }
        }
        return c0177a;
    }

    public static eg.a b(s sVar, u uVar) {
        String str;
        String str2;
        a.C0177a a10 = a(sVar);
        if (!uVar.equals(u.H())) {
            o oVar = null;
            String str3 = null;
            if (!TextUtils.isEmpty(uVar.G())) {
                str = uVar.G();
            } else {
                str = null;
            }
            if (uVar.J()) {
                z I = uVar.I();
                if (!TextUtils.isEmpty(I.I())) {
                    str2 = I.I();
                } else {
                    str2 = null;
                }
                if (!TextUtils.isEmpty(I.H())) {
                    str3 = I.H();
                }
                if (!TextUtils.isEmpty(str3)) {
                    oVar = new o(str2, str3);
                } else {
                    throw new IllegalArgumentException("Text model must have a color");
                }
            }
            if (!TextUtils.isEmpty(str)) {
                if (oVar != null) {
                    a10.f12914b = new d(oVar, str);
                } else {
                    throw new IllegalArgumentException("Button model must have text");
                }
            } else {
                throw new IllegalArgumentException("Button model must have a color");
            }
        }
        return new eg.a(a10.f12913a, a10.f12914b);
    }

    public static o c(z zVar) {
        String str;
        String str2 = null;
        if (!TextUtils.isEmpty(zVar.H())) {
            str = zVar.H();
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(zVar.I())) {
            str2 = zVar.I();
        }
        if (!TextUtils.isEmpty(str)) {
            return new o(str2, str);
        }
        throw new IllegalArgumentException("Text model must have a color");
    }
}
