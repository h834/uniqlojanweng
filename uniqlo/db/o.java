package db;

import android.content.Context;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.internal.i0;
import com.google.android.gms.internal.p000authapi.zbb;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
/* loaded from: classes.dex */
public abstract class o extends zbb {
    public o() {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService");
    }

    @Override // com.google.android.gms.internal.p000authapi.zbb
    public final boolean zba(int i10, Parcel parcel, Parcel parcel2, int i11) {
        boolean z10;
        BasePendingResult b9;
        boolean z11;
        BasePendingResult b10;
        if (i10 != 1) {
            if (i10 != 2) {
                return false;
            }
            s sVar = (s) this;
            sVar.b();
            n.a(sVar.f11927a).b();
        } else {
            s sVar2 = (s) this;
            sVar2.b();
            Context context = sVar2.f11927a;
            b a10 = b.a(context);
            GoogleSignInAccount b11 = a10.b();
            GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.f8445t;
            if (b11 != null) {
                googleSignInOptions = a10.c();
            }
            com.google.android.gms.common.internal.r.j(googleSignInOptions);
            cb.a aVar = new cb.a(context, googleSignInOptions);
            if (b11 != null) {
                com.google.android.gms.common.api.d asGoogleApiClient = aVar.asGoogleApiClient();
                Context applicationContext = aVar.getApplicationContext();
                if (aVar.a() == 3) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                m.f11924a.a("Revoking access", new Object[0]);
                String e10 = b.a(applicationContext).e("refreshToken");
                m.a(applicationContext);
                if (z11) {
                    if (e10 == null) {
                        ib.a aVar2 = e.f11916c;
                        Status status = new Status(4, null, null, null);
                        com.google.android.gms.common.internal.r.a("Status code must not be SUCCESS", !status.X());
                        b10 = new com.google.android.gms.common.api.l(status);
                        b10.setResult(status);
                    } else {
                        e eVar = new e(e10);
                        new Thread(eVar).start();
                        b10 = eVar.f11918b;
                    }
                } else {
                    b10 = asGoogleApiClient.b(new k(asGoogleApiClient));
                }
                aj.t tVar = new aj.t();
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                b10.addStatusListener(new i0(b10, taskCompletionSource, tVar));
                taskCompletionSource.getTask();
            } else {
                com.google.android.gms.common.api.d asGoogleApiClient2 = aVar.asGoogleApiClient();
                Context applicationContext2 = aVar.getApplicationContext();
                if (aVar.a() == 3) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                m.f11924a.a("Signing out", new Object[0]);
                m.a(applicationContext2);
                if (z10) {
                    Status status2 = Status.f8485e;
                    com.google.android.gms.common.internal.r.k(status2, "Result must not be null");
                    b9 = new com.google.android.gms.common.api.internal.r(asGoogleApiClient2);
                    b9.setResult(status2);
                } else {
                    b9 = asGoogleApiClient2.b(new i(asGoogleApiClient2));
                }
                aj.t tVar2 = new aj.t();
                TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                b9.addStatusListener(new i0(b9, taskCompletionSource2, tVar2));
                taskCompletionSource2.getTask();
            }
        }
        return true;
    }
}
