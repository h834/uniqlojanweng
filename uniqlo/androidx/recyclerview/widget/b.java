package androidx.recyclerview.widget;

import androidx.annotation.NonNull;

/* compiled from: BatchingListUpdateCallback.java */
/* loaded from: classes.dex */
public final class b implements s {

    /* renamed from: a, reason: collision with root package name */
    public final s f5663a;

    /* renamed from: b, reason: collision with root package name */
    public int f5664b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f5665c = -1;

    /* renamed from: d, reason: collision with root package name */
    public int f5666d = -1;

    /* renamed from: e, reason: collision with root package name */
    public Object f5667e = null;

    public b(@NonNull s sVar) {
        this.f5663a = sVar;
    }

    @Override // androidx.recyclerview.widget.s
    public final void a(Object obj, int i10, int i11) {
        int i12;
        if (this.f5664b == 3) {
            int i13 = this.f5665c;
            int i14 = this.f5666d;
            if (i10 <= i13 + i14 && (i12 = i10 + i11) >= i13 && this.f5667e == obj) {
                this.f5665c = Math.min(i10, i13);
                this.f5666d = Math.max(i14 + i13, i12) - this.f5665c;
                return;
            }
        }
        e();
        this.f5665c = i10;
        this.f5666d = i11;
        this.f5667e = obj;
        this.f5664b = 3;
    }

    @Override // androidx.recyclerview.widget.s
    public final void b(int i10, int i11) {
        e();
        this.f5663a.b(i10, i11);
    }

    @Override // androidx.recyclerview.widget.s
    public final void c(int i10, int i11) {
        int i12;
        if (this.f5664b == 1 && i10 >= (i12 = this.f5665c)) {
            int i13 = this.f5666d;
            if (i10 <= i12 + i13) {
                this.f5666d = i13 + i11;
                this.f5665c = Math.min(i10, i12);
                return;
            }
        }
        e();
        this.f5665c = i10;
        this.f5666d = i11;
        this.f5664b = 1;
    }

    @Override // androidx.recyclerview.widget.s
    public final void d(int i10, int i11) {
        int i12;
        if (this.f5664b == 2 && (i12 = this.f5665c) >= i10 && i12 <= i10 + i11) {
            this.f5666d += i11;
            this.f5665c = i10;
        } else {
            e();
            this.f5665c = i10;
            this.f5666d = i11;
            this.f5664b = 2;
        }
    }

    public final void e() {
        int i10 = this.f5664b;
        if (i10 == 0) {
            return;
        }
        s sVar = this.f5663a;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    sVar.a(this.f5667e, this.f5665c, this.f5666d);
                }
            } else {
                sVar.d(this.f5665c, this.f5666d);
            }
        } else {
            sVar.c(this.f5665c, this.f5666d);
        }
        this.f5667e = null;
        this.f5664b = 0;
    }
}
