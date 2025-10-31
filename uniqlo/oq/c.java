package oq;

import bq.q;
import bq.r;

/* compiled from: SingleJust.java */
/* loaded from: classes2.dex */
public final class c<T> extends q<T> {

    /* renamed from: a, reason: collision with root package name */
    public final T f26901a;

    /* JADX WARN: Multi-variable type inference failed */
    public c(Boolean bool) {
        this.f26901a = bool;
    }

    @Override // bq.q
    public final void e(r<? super T> rVar) {
        rVar.b(gq.c.INSTANCE);
        rVar.onSuccess(this.f26901a);
    }
}
