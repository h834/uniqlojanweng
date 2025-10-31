package gg;

import com.google.android.gms.tasks.TaskCompletionSource;
import ig.c;

/* compiled from: GetAuthTokenListener.java */
/* loaded from: classes2.dex */
public final class d implements h {

    /* renamed from: a, reason: collision with root package name */
    public final i f14776a;

    /* renamed from: b, reason: collision with root package name */
    public final TaskCompletionSource<f> f14777b;

    public d(i iVar, TaskCompletionSource<f> taskCompletionSource) {
        this.f14776a = iVar;
        this.f14777b = taskCompletionSource;
    }

    @Override // gg.h
    public final boolean a(Exception exc) {
        this.f14777b.trySetException(exc);
        return true;
    }

    @Override // gg.h
    public final boolean b(ig.a aVar) {
        boolean z10;
        if (aVar.f() == c.a.REGISTERED) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 || this.f14776a.b(aVar)) {
            return false;
        }
        String str = aVar.f16982d;
        if (str != null) {
            Long valueOf = Long.valueOf(aVar.f16984f);
            Long valueOf2 = Long.valueOf(aVar.f16985g);
            String str2 = "";
            if (valueOf == null) {
                str2 = "".concat(" tokenExpirationTimestamp");
            }
            if (valueOf2 == null) {
                str2 = a0.f.h(str2, " tokenCreationTimestamp");
            }
            if (str2.isEmpty()) {
                this.f14777b.setResult(new a(str, valueOf.longValue(), valueOf2.longValue()));
                return true;
            }
            throw new IllegalStateException("Missing required properties:".concat(str2));
        }
        throw new NullPointerException("Null token");
    }
}
