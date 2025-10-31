package com.google.android.gms.internal.p000authapi;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.google.android.gms.common.api.internal.p;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.internal.base.zau;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import fb.d;
import java.util.Iterator;
import java.util.Set;
import za.b;
import za.d0;
import za.e;
import za.f;
import za.j;
import za.k;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
/* loaded from: classes.dex */
public final class zbbg extends c implements j {
    private static final a.g zba;
    private static final a.AbstractC0105a zbb;
    private static final a zbc;
    private final String zbd;

    static {
        a.g gVar = new a.g();
        zba = gVar;
        zbbb zbbbVar = new zbbb();
        zbb = zbbbVar;
        zbc = new a("Auth.Api.Identity.SignIn.API", zbbbVar, gVar);
    }

    public zbbg(@NonNull Activity activity, @NonNull d0 d0Var) {
        super(activity, (a<d0>) zbc, d0Var, c.a.f8499c);
        this.zbd = zbbj.zba();
    }

    @Override // za.j
    public final Task<za.c> beginSignIn(@NonNull b bVar) {
        r.j(bVar);
        new b.d(false);
        new b.a(false, null, null, true, null, null, false);
        new b.c(false, null, null);
        new b.C0546b(null, false);
        b.a aVar = bVar.f38226b;
        r.j(aVar);
        b.d dVar = bVar.f38225a;
        r.j(dVar);
        b.c cVar = bVar.f38230f;
        r.j(cVar);
        b.C0546b c0546b = bVar.f38231i;
        r.j(c0546b);
        final b bVar2 = new b(dVar, aVar, this.zbd, bVar.f38228d, bVar.f38229e, cVar, c0546b);
        s.a aVar2 = new s.a();
        aVar2.f8632c = new d[]{zbbi.zba};
        aVar2.f8630a = new p() { // from class: com.google.android.gms.internal.auth-api.zbax
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.p
            public final void accept(Object obj, Object obj2) {
                zbbg zbbgVar = zbbg.this;
                b bVar3 = bVar2;
                zbbc zbbcVar = new zbbc(zbbgVar, (TaskCompletionSource) obj2);
                zbam zbamVar = (zbam) ((zbbh) obj).getService();
                r.j(bVar3);
                zbamVar.zbc(zbbcVar, bVar3);
            }
        };
        aVar2.f8631b = false;
        aVar2.f8633d = 1553;
        return doRead(aVar2.a());
    }

    public final String getPhoneNumberFromIntent(Intent intent) {
        if (intent != null) {
            Status status = (Status) gb.d.a(intent, "status", Status.CREATOR);
            if (status != null) {
                if (status.X()) {
                    String stringExtra = intent.getStringExtra("phone_number_hint_result");
                    if (stringExtra != null) {
                        return stringExtra;
                    }
                    throw new ApiException(Status.f8487i);
                }
                throw new ApiException(status);
            }
            throw new ApiException(Status.f8489q);
        }
        throw new ApiException(Status.f8487i);
    }

    public final Task<PendingIntent> getPhoneNumberHintIntent(@NonNull final e eVar) {
        r.j(eVar);
        s.a aVar = new s.a();
        aVar.f8632c = new d[]{zbbi.zbh};
        aVar.f8630a = new p() { // from class: com.google.android.gms.internal.auth-api.zbba
            @Override // com.google.android.gms.common.api.internal.p
            public final void accept(Object obj, Object obj2) {
                zbbg.this.zba(eVar, (zbbh) obj, (TaskCompletionSource) obj2);
            }
        };
        aVar.f8633d = 1653;
        return doRead(aVar.a());
    }

    public final k getSignInCredentialFromIntent(Intent intent) {
        if (intent != null) {
            Status status = (Status) gb.d.a(intent, "status", Status.CREATOR);
            if (status != null) {
                if (status.X()) {
                    k kVar = (k) gb.d.a(intent, "sign_in_credential", k.CREATOR);
                    if (kVar != null) {
                        return kVar;
                    }
                    throw new ApiException(Status.f8487i);
                }
                throw new ApiException(status);
            }
            throw new ApiException(Status.f8489q);
        }
        throw new ApiException(Status.f8487i);
    }

    @Override // za.j
    public final Task<PendingIntent> getSignInIntent(@NonNull f fVar) {
        r.j(fVar);
        String str = fVar.f38247a;
        r.j(str);
        final f fVar2 = new f(str, fVar.f38252f, fVar.f38248b, this.zbd, fVar.f38250d, fVar.f38251e);
        s.a aVar = new s.a();
        aVar.f8632c = new d[]{zbbi.zbf};
        aVar.f8630a = new p() { // from class: com.google.android.gms.internal.auth-api.zbay
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.p
            public final void accept(Object obj, Object obj2) {
                zbbg zbbgVar = zbbg.this;
                f fVar3 = fVar2;
                zbbe zbbeVar = new zbbe(zbbgVar, (TaskCompletionSource) obj2);
                zbam zbamVar = (zbam) ((zbbh) obj).getService();
                r.j(fVar3);
                zbamVar.zbe(zbbeVar, fVar3);
            }
        };
        aVar.f8633d = 1555;
        return doRead(aVar.a());
    }

    public final Task<Void> signOut() {
        getApplicationContext().getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set set = com.google.android.gms.common.api.d.f8502a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        if (!it.hasNext()) {
            synchronized (com.google.android.gms.common.api.internal.f.f8531z) {
                com.google.android.gms.common.api.internal.f fVar = com.google.android.gms.common.api.internal.f.A;
                if (fVar != null) {
                    fVar.f8540q.incrementAndGet();
                    zau zauVar = fVar.f8544v;
                    zauVar.sendMessageAtFrontOfQueue(zauVar.obtainMessage(10));
                }
            }
            s.a aVar = new s.a();
            aVar.f8632c = new d[]{zbbi.zbb};
            aVar.f8630a = new p() { // from class: com.google.android.gms.internal.auth-api.zbaz
                @Override // com.google.android.gms.common.api.internal.p
                public final void accept(Object obj, Object obj2) {
                    zbbg.this.zbb((zbbh) obj, (TaskCompletionSource) obj2);
                }
            };
            aVar.f8631b = false;
            aVar.f8633d = 1554;
            return doWrite(aVar.a());
        }
        ((com.google.android.gms.common.api.d) it.next()).getClass();
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void zba(e eVar, zbbh zbbhVar, TaskCompletionSource taskCompletionSource) {
        ((zbam) zbbhVar.getService()).zbd(new zbbf(this, taskCompletionSource), eVar, this.zbd);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void zbb(zbbh zbbhVar, TaskCompletionSource taskCompletionSource) {
        ((zbam) zbbhVar.getService()).zbf(new zbbd(this, taskCompletionSource), this.zbd);
    }

    public zbbg(@NonNull Context context, @NonNull d0 d0Var) {
        super(context, (a<d0>) zbc, d0Var, c.a.f8499c);
        this.zbd = zbbj.zba();
    }
}
