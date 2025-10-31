package nr;

/* compiled from: AppendOnlyLinkedArrayList.java */
/* loaded from: classes2.dex */
public final class a<T> {

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f25509a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f25510b;

    /* renamed from: c, reason: collision with root package name */
    public int f25511c;

    public a() {
        Object[] objArr = new Object[5];
        this.f25509a = objArr;
        this.f25510b = objArr;
    }

    public final void a(T t7) {
        int i10 = this.f25511c;
        if (i10 == 4) {
            Object[] objArr = new Object[5];
            this.f25510b[4] = objArr;
            this.f25510b = objArr;
            i10 = 0;
        }
        this.f25510b[i10] = t7;
        this.f25511c = i10 + 1;
    }
}
