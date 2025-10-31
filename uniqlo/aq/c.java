package aq;

import com.google.android.gms.tasks.OnFailureListener;
import yb.u0;

/* compiled from: Tag.java */
/* loaded from: classes2.dex */
public final class c implements OnFailureListener {

    /* renamed from: a, reason: collision with root package name */
    public Object f6224a;

    /* renamed from: b, reason: collision with root package name */
    public long f6225b;

    public /* synthetic */ c() {
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        ((u0) this.f6224a).f37324c.set(this.f6225b);
    }

    public /* synthetic */ c(long j10, Object obj) {
        this.f6224a = obj;
        this.f6225b = j10;
    }
}
