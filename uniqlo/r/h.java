package r;

import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import com.uniqlo.sg.catalogue.R;

/* compiled from: BiometricFragment.java */
/* loaded from: classes.dex */
public final class h implements androidx.lifecycle.y<d> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f28910a;

    public h(e eVar) {
        this.f28910a = eVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x009f, code lost:
    
        if (r9 != false) goto L55;
     */
    @Override // androidx.lifecycle.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(d dVar) {
        boolean z10;
        boolean b9;
        boolean z11;
        boolean b10;
        d dVar2 = dVar;
        if (dVar2 != null) {
            e eVar = this.f28910a;
            eVar.getClass();
            int i10 = 0;
            int i11 = dVar2.f28897a;
            switch (i11) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                    z10 = true;
                    break;
                case 6:
                default:
                    z10 = false;
                    break;
            }
            if (!z10) {
                i11 = 8;
            }
            Context u = eVar.u();
            int i12 = Build.VERSION.SDK_INT;
            if (i12 < 29) {
                if (i11 != 7 && i11 != 9) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (z11 && u != null) {
                    KeyguardManager a10 = e0.a(u);
                    if (a10 == null) {
                        b10 = false;
                    } else {
                        b10 = e0.b(a10);
                    }
                    if (b10 && c.a(eVar.g0.s())) {
                        eVar.x0();
                        eVar.g0.u(null);
                    }
                }
            }
            boolean w02 = eVar.w0();
            CharSequence charSequence = dVar2.f28898b;
            if (w02) {
                if (charSequence == null) {
                    charSequence = a0.a(eVar.u(), i11);
                }
                if (i11 == 5) {
                    int i13 = eVar.g0.f28944t;
                    if (i13 == 0 || i13 == 3) {
                        eVar.z0(i11, charSequence);
                    }
                    eVar.t0();
                } else {
                    if (eVar.g0.E) {
                        eVar.y0(i11, charSequence);
                    } else {
                        eVar.B0(charSequence);
                        Handler handler = eVar.f28900f0;
                        n nVar = new n(eVar, i11, charSequence);
                        Context u10 = eVar.u();
                        if (u10 != null) {
                            String str = Build.MODEL;
                            if (i12 != 28) {
                                b9 = false;
                            } else {
                                b9 = z.b(R.array.hide_fingerprint_instantly_prefixes, u10, str);
                            }
                        }
                        i10 = 2000;
                        handler.postDelayed(nVar, i10);
                    }
                    eVar.g0.E = true;
                }
            } else {
                if (charSequence == null) {
                    charSequence = eVar.y(R.string.default_error_msg) + " " + i11;
                }
                eVar.y0(i11, charSequence);
            }
            eVar.g0.u(null);
        }
    }
}
