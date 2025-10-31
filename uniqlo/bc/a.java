package bc;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.d;
import com.google.android.gms.common.api.internal.a1;
import com.google.android.gms.common.api.internal.y0;
import com.google.android.gms.common.internal.c;
import com.google.android.gms.common.internal.j0;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.internal.base.zac;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class a extends com.google.android.gms.common.internal.h<g> implements ac.f {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f6689e = 0;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f6690a;

    /* renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.common.internal.e f6691b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f6692c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f6693d;

    public a(@NonNull Context context, @NonNull Looper looper, @NonNull com.google.android.gms.common.internal.e eVar, @NonNull Bundle bundle, @NonNull d.a aVar, @NonNull d.b bVar) {
        super(context, looper, 44, eVar, aVar, bVar);
        this.f6690a = true;
        this.f6691b = eVar;
        this.f6692c = bundle;
        this.f6693d = eVar.h;
    }

    @Override // ac.f
    public final void a() {
        connect(new c.d());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ac.f
    public final void b(f fVar) {
        GoogleSignInAccount googleSignInAccount;
        if (fVar != null) {
            try {
                Account account = this.f6691b.f8689a;
                if (account == null) {
                    account = new Account(com.google.android.gms.common.internal.c.DEFAULT_ACCOUNT, "com.google");
                }
                if (com.google.android.gms.common.internal.c.DEFAULT_ACCOUNT.equals(account.name)) {
                    googleSignInAccount = db.b.a(getContext()).b();
                } else {
                    googleSignInAccount = null;
                }
                Integer num = this.f6693d;
                r.j(num);
                j0 j0Var = new j0(2, account, num.intValue(), googleSignInAccount);
                g gVar = (g) getService();
                j jVar = new j(1, j0Var);
                Parcel zaa = gVar.zaa();
                zac.zac(zaa, jVar);
                zac.zad(zaa, fVar);
                gVar.zac(12, zaa);
                return;
            } catch (RemoteException e10) {
                Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
                try {
                    a1 a1Var = (a1) fVar;
                    a1Var.f8508b.post(new y0(a1Var, new l(1, new fb.b(8, null), null)));
                    return;
                } catch (RemoteException unused) {
                    Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e10);
                    return;
                }
            }
        }
        throw new NullPointerException("Expecting a valid ISignInCallbacks");
    }

    @Override // com.google.android.gms.common.internal.c
    @NonNull
    public final /* synthetic */ IInterface createServiceInterface(@NonNull IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        if (queryLocalInterface instanceof g) {
            return (g) queryLocalInterface;
        }
        return new g(iBinder);
    }

    @Override // com.google.android.gms.common.internal.c
    @NonNull
    public final Bundle getGetServiceRequestExtraArgs() {
        com.google.android.gms.common.internal.e eVar = this.f6691b;
        boolean equals = getContext().getPackageName().equals(eVar.f8693e);
        Bundle bundle = this.f6692c;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", eVar.f8693e);
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.c, com.google.android.gms.common.api.a.f
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.c
    @NonNull
    public final String getServiceDescriptor() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.c
    @NonNull
    public final String getStartServiceAction() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // com.google.android.gms.common.internal.c, com.google.android.gms.common.api.a.f
    public final boolean requiresSignIn() {
        return this.f6690a;
    }
}
