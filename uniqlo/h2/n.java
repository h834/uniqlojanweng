package h2;

import android.content.Context;
import androidx.media3.exoplayer.source.i;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class n implements wd.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15357a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15358b;

    public /* synthetic */ n(Object obj, int i10) {
        this.f15357a = i10;
        this.f15358b = obj;
    }

    @Override // wd.r
    public final Object get() {
        int i10 = this.f15357a;
        Object obj = this.f15358b;
        switch (i10) {
            case 0:
                return new k((Context) obj);
            default:
                try {
                    return (i.a) ((Class) obj).getConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Exception e10) {
                    throw new IllegalStateException(e10);
                }
        }
    }
}
