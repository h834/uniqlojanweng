package w2;

import d2.y;
import w2.h;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class g implements wd.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f33756a;

    public /* synthetic */ g(h hVar) {
        this.f33756a = hVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0038, code lost:
    
        if (r2.equals("audio/ac4") == false) goto L16;
     */
    @Override // wd.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        boolean z10;
        boolean z11;
        h.e eVar;
        h.e eVar2;
        h hVar = this.f33756a;
        androidx.media3.common.i iVar = (androidx.media3.common.i) obj;
        synchronized (hVar.f33759c) {
            z10 = true;
            if (hVar.f33763g.f33791s0 && !hVar.f33762f) {
                char c10 = 2;
                if (iVar.G > 2) {
                    String str = iVar.f3973t;
                    if (str != null) {
                        switch (str.hashCode()) {
                            case -2123537834:
                                if (str.equals("audio/eac3-joc")) {
                                    c10 = 0;
                                    break;
                                }
                                c10 = 65535;
                                break;
                            case 187078296:
                                if (str.equals("audio/ac3")) {
                                    c10 = 1;
                                    break;
                                }
                                c10 = 65535;
                                break;
                            case 187078297:
                                break;
                            case 1504578661:
                                if (str.equals("audio/eac3")) {
                                    c10 = 3;
                                    break;
                                }
                                c10 = 65535;
                                break;
                            default:
                                c10 = 65535;
                                break;
                        }
                        switch (c10) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                                z11 = true;
                                break;
                        }
                        if ((z11 || (y.f11361a >= 32 && (eVar2 = hVar.h) != null && eVar2.f33805b)) && (y.f11361a < 32 || (eVar = hVar.h) == null || !eVar.f33805b || !eVar.c() || !hVar.h.d() || !hVar.h.a(hVar.f33764i, iVar))) {
                            z10 = false;
                        }
                    }
                    z11 = false;
                    if (z11) {
                    }
                    z10 = false;
                }
            }
        }
        return z10;
    }
}
