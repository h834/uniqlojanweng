package h1;

import androidx.annotation.NonNull;
import h1.k;

/* compiled from: BaseObservable.java */
/* loaded from: classes.dex */
public class a implements k {

    /* renamed from: a, reason: collision with root package name */
    public transient u f15056a;

    @Override // h1.k
    public final void c(@NonNull k.a aVar) {
        synchronized (this) {
            u uVar = this.f15056a;
            if (uVar == null) {
                return;
            }
            uVar.g(aVar);
        }
    }

    @Override // h1.k
    public final void h(@NonNull k.a aVar) {
        synchronized (this) {
            if (this.f15056a == null) {
                this.f15056a = new u();
            }
        }
        this.f15056a.b(aVar);
    }

    public final void k() {
        synchronized (this) {
            u uVar = this.f15056a;
            if (uVar == null) {
                return;
            }
            uVar.d(0, this, null);
        }
    }

    public final void o(int i10) {
        synchronized (this) {
            u uVar = this.f15056a;
            if (uVar == null) {
                return;
            }
            uVar.d(i10, this, null);
        }
    }
}
