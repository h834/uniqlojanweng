package u5;

import android.content.Context;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;

/* compiled from: LottieCompositionFactory.java */
/* loaded from: classes.dex */
public final class g implements Callable<o<c>> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f32074a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f32075b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f32076c;

    public g(WeakReference weakReference, Context context, int i10) {
        this.f32074a = weakReference;
        this.f32075b = context;
        this.f32076c = i10;
    }

    @Override // java.util.concurrent.Callable
    public final o<c> call() {
        Context context = (Context) this.f32074a.get();
        if (context == null) {
            context = this.f32075b;
        }
        int i10 = this.f32076c;
        try {
            return d.b(context.getResources().openRawResource(i10), d.f(context, i10));
        } catch (Resources.NotFoundException e10) {
            return new o<>(e10);
        }
    }
}
