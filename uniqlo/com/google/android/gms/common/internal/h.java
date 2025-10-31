package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.d;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public abstract class h<T extends IInterface> extends c<T> implements a.f {
    private static volatile Executor zaa;
    private final e zab;
    private final Set zac;
    private final Account zad;

    public h(@NonNull Context context, @NonNull Handler handler, int i10, @NonNull e eVar) {
        super(context, handler, i.a(context), fb.e.f13684d, i10, null, null);
        r.j(eVar);
        this.zab = eVar;
        this.zad = eVar.f8689a;
        this.zac = zaa(eVar.f8691c);
    }

    private final Set zaa(@NonNull Set set) {
        Set<Scope> validateScopes = validateScopes(set);
        Iterator<Scope> it = validateScopes.iterator();
        while (it.hasNext()) {
            if (!set.contains(it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return validateScopes;
    }

    @Override // com.google.android.gms.common.internal.c
    public final Account getAccount() {
        return this.zad;
    }

    @Override // com.google.android.gms.common.internal.c
    public Executor getBindServiceExecutor() {
        return null;
    }

    @NonNull
    public final e getClientSettings() {
        return this.zab;
    }

    @NonNull
    public fb.d[] getRequiredFeatures() {
        return new fb.d[0];
    }

    @Override // com.google.android.gms.common.internal.c
    @NonNull
    public final Set<Scope> getScopes() {
        return this.zac;
    }

    @Override // com.google.android.gms.common.api.a.f
    @NonNull
    public Set<Scope> getScopesForConnectionlessNonSignIn() {
        if (requiresSignIn()) {
            return this.zac;
        }
        return Collections.emptySet();
    }

    public h(@NonNull Context context, @NonNull Looper looper, int i10, @NonNull e eVar) {
        this(context, looper, i.a(context), fb.e.f13684d, i10, eVar, null, null);
    }

    @Deprecated
    public h(@NonNull Context context, @NonNull Looper looper, int i10, @NonNull e eVar, @NonNull d.a aVar, @NonNull d.b bVar) {
        this(context, looper, i10, eVar, (com.google.android.gms.common.api.internal.e) aVar, (com.google.android.gms.common.api.internal.m) bVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h(@NonNull Context context, @NonNull Looper looper, int i10, @NonNull e eVar, @NonNull com.google.android.gms.common.api.internal.e eVar2, @NonNull com.google.android.gms.common.api.internal.m mVar) {
        this(context, looper, r3, r4, i10, eVar, eVar2, mVar);
        j1 a10 = i.a(context);
        fb.e eVar3 = fb.e.f13684d;
        r.j(eVar2);
        r.j(mVar);
    }

    public h(@NonNull Context context, @NonNull Looper looper, @NonNull i iVar, @NonNull fb.e eVar, int i10, @NonNull e eVar2, com.google.android.gms.common.api.internal.e eVar3, com.google.android.gms.common.api.internal.m mVar) {
        super(context, looper, iVar, eVar, i10, eVar3 == null ? null : new e0(eVar3), mVar == null ? null : new f0(mVar), eVar2.f8694f);
        this.zab = eVar2;
        this.zad = eVar2.f8689a;
        this.zac = zaa(eVar2.f8691c);
    }

    @NonNull
    public Set<Scope> validateScopes(@NonNull Set<Scope> set) {
        return set;
    }
}
