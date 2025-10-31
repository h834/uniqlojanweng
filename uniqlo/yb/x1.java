package yb;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.measurement.zzs;
import com.google.android.gms.internal.measurement.zzv;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseNetworkException;
import com.google.firebase.auth.internal.RecaptchaActivity;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public class x1 implements zzv, d6, OnFailureListener, Continuation, sh.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37429a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f37430b;

    public /* synthetic */ x1(Object obj, int i10) {
        this.f37429a = i10;
        this.f37430b = obj;
    }

    @Override // yb.d6
    public final void d(String str, String str2, Bundle bundle) {
        boolean isEmpty = TextUtils.isEmpty(str);
        Object obj = this.f37430b;
        if (isEmpty) {
            d2 d2Var = ((s5) obj).f37288t;
            if (d2Var != null) {
                w0 w0Var = d2Var.f36894q;
                d2.d(w0Var);
                w0Var.f37404i.b("AppId not known when logging event", str2);
                return;
            }
            return;
        }
        ((s5) obj).zzl().r(new q4(this, str, str2, bundle, 2));
    }

    @Override // sh.o
    public final zh.b e(String str, sh.a aVar, int i10, int i11, HashMap hashMap) {
        if (aVar == sh.a.UPC_A) {
            return ((hi.j) this.f37430b).e("0".concat(String.valueOf(str)), sh.a.EAN_13, i10, i11, hashMap);
        }
        throw new IllegalArgumentException("Can only encode UPC-A, but got ".concat(String.valueOf(aVar)));
    }

    public final void f(Object obj) {
        ((ArrayList) this.f37430b).add(String.valueOf(obj));
    }

    public final void g(Object obj, String str) {
        ((ArrayList) this.f37430b).add(str + "=" + obj);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        long j10;
        if (exc instanceof FirebaseNetworkException) {
            ib.a aVar = qe.q.f28418e;
            aVar.e("Failure to refresh token; scheduling refresh after failure", new Object[0]);
            qe.q qVar = (qe.q) ((i2) this.f37430b).f37004c;
            int i10 = (int) qVar.f28420b;
            if (i10 != 30 && i10 != 60 && i10 != 120 && i10 != 240 && i10 != 480) {
                if (i10 != 960) {
                    j10 = 30;
                } else {
                    j10 = 960;
                }
            } else {
                j10 = 2 * qVar.f28420b;
            }
            qVar.f28420b = j10;
            qVar.f28419a = (qVar.f28420b * 1000) + System.currentTimeMillis();
            aVar.e(a0.f.g("Scheduling refresh for ", qVar.f28419a), new Object[0]);
            qVar.f28421c.postDelayed(qVar.f28422d, qVar.f28420b * 1000);
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Uri uri = (Uri) this.f37430b;
        qe.o0 o0Var = RecaptchaActivity.f9874c;
        Uri.Builder buildUpon = uri.buildUpon();
        if (task.isSuccessful()) {
            ne.a aVar = (ne.a) task.getResult();
            if (aVar.a() != null) {
                Log.w("RecaptchaActivity", "Error getting App Check token; using placeholder token instead. Error: ".concat(String.valueOf(aVar.a())));
            }
            buildUpon.fragment("fac=" + aVar.b());
        } else {
            Log.e("RecaptchaActivity", "Unexpected error getting App Check token: " + task.getException().getMessage());
        }
        return buildUpon.build();
    }

    public final String toString() {
        int i10 = this.f37429a;
        Object obj = this.f37430b;
        switch (i10) {
            case 4:
                return ((Field) obj).toString();
            case 5:
            default:
                return super.toString();
            case 6:
                return ((ArrayList) obj).toString();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void zza(zzs zzsVar, String str, List list, boolean z10, boolean z11) {
        y0 y0Var;
        int i10 = z1.f37460a[zzsVar.ordinal()];
        Object obj = this.f37430b;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        y0Var = ((r1) obj).zzj().u;
                    } else {
                        y0Var = ((r1) obj).zzj().f37411w;
                    }
                } else if (z10) {
                    y0Var = ((r1) obj).zzj().f37408s;
                } else if (!z11) {
                    y0Var = ((r1) obj).zzj().f37409t;
                } else {
                    y0Var = ((r1) obj).zzj().f37407r;
                }
            } else if (z10) {
                y0Var = ((r1) obj).zzj().f37405p;
            } else if (!z11) {
                y0Var = ((r1) obj).zzj().f37406q;
            } else {
                y0Var = ((r1) obj).zzj().f37404i;
            }
        } else {
            y0Var = ((r1) obj).zzj().f37410v;
        }
        int size = list.size();
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    y0Var.a(str);
                    return;
                } else {
                    y0Var.d(str, list.get(0), list.get(1), list.get(2));
                    return;
                }
            }
            y0Var.c(str, list.get(0), list.get(1));
            return;
        }
        y0Var.b(str, list.get(0));
    }

    public x1(int i10) {
        this.f37429a = i10;
        if (i10 == 6) {
            this.f37430b = new ArrayList();
        } else if (i10 != 7) {
            this.f37430b = new hi.j();
        } else {
            this.f37430b = new AtomicInteger();
        }
    }
}
