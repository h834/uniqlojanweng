package h1;

import java.io.Serializable;

/* compiled from: ObservableField.java */
/* loaded from: classes.dex */
public final class o<T> extends b implements Serializable {

    /* renamed from: b, reason: collision with root package name */
    public T f15070b;

    /* JADX WARN: Multi-variable type inference failed */
    public o(Serializable serializable) {
        this.f15070b = serializable;
    }

    public final void s(T t7) {
        if (t7 != this.f15070b) {
            this.f15070b = t7;
            k();
        }
    }

    public o() {
    }
}
