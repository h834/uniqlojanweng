package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.b;
import com.google.android.gms.common.api.g;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public abstract class c<R extends com.google.android.gms.common.api.g, A extends a.b> extends BasePendingResult<R> implements d<R> {
    private final com.google.android.gms.common.api.a<?> api;
    private final a.c<A> clientKey;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Deprecated
    public c(@NonNull a.c<A> cVar, @NonNull com.google.android.gms.common.api.d dVar) {
        super(dVar);
        if (dVar != null) {
            com.google.android.gms.common.internal.r.j(cVar);
            this.clientKey = cVar;
            this.api = null;
            return;
        }
        throw new NullPointerException("GoogleApiClient must not be null");
    }

    private void setFailedResult(@NonNull RemoteException remoteException) {
        setFailedResult(new Status(8, remoteException.getLocalizedMessage(), null, null));
    }

    public abstract void doExecute(@NonNull A a10);

    public final com.google.android.gms.common.api.a<?> getApi() {
        return this.api;
    }

    @NonNull
    public final a.c<A> getClientKey() {
        return this.clientKey;
    }

    public final void run(@NonNull A a10) {
        try {
            doExecute(a10);
        } catch (DeadObjectException e10) {
            setFailedResult(e10);
            throw e10;
        } catch (RemoteException e11) {
            setFailedResult(e11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.d
    public /* bridge */ /* synthetic */ void setResult(@NonNull Object obj) {
        super.setResult((c<R, A>) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NonNull com.google.android.gms.common.api.a<?> aVar, @NonNull com.google.android.gms.common.api.d dVar) {
        super(dVar);
        if (dVar != null) {
            if (aVar != null) {
                this.clientKey = aVar.f8496b;
                this.api = aVar;
                return;
            }
            throw new NullPointerException("Api must not be null");
        }
        throw new NullPointerException("GoogleApiClient must not be null");
    }

    public final void setFailedResult(@NonNull Status status) {
        com.google.android.gms.common.internal.r.a("Failed result must not be success", !status.X());
        R createFailedResult = createFailedResult(status);
        setResult((c<R, A>) createFailedResult);
        onSetFailedResult(createFailedResult);
    }

    public c(@NonNull BasePendingResult.a<R> aVar) {
        super(aVar);
        this.clientKey = new a.c<>();
        this.api = null;
    }

    public void onSetFailedResult(@NonNull R r10) {
    }
}
