package h2;

import android.content.Context;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class m implements wd.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15355a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15356b;

    public /* synthetic */ m(Object obj, int i10) {
        this.f15355a = i10;
        this.f15356b = obj;
    }

    @Override // wd.r
    public final Object get() {
        int i10 = this.f15355a;
        Object obj = this.f15356b;
        switch (i10) {
            case 0:
                return (l0) obj;
            default:
                return new w2.h((Context) obj);
        }
    }
}
