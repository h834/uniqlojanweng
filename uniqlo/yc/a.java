package yc;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;

/* compiled from: MaterialBackAnimationHelper.java */
/* loaded from: classes2.dex */
public abstract class a<V extends View> {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final TimeInterpolator f37484a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final V f37485b;

    /* renamed from: c, reason: collision with root package name */
    public final int f37486c;

    /* renamed from: d, reason: collision with root package name */
    public final int f37487d;

    /* renamed from: e, reason: collision with root package name */
    public final int f37488e;

    /* renamed from: f, reason: collision with root package name */
    public androidx.activity.c f37489f;

    public a(@NonNull V v4) {
        this.f37485b = v4;
        Context context = v4.getContext();
        this.f37484a = j.d(context, R.attr.motionEasingStandardDecelerateInterpolator, x0.a.b(0.0f, 0.0f, 0.0f, 1.0f));
        this.f37486c = j.c(context, R.attr.motionDurationMedium2, 300);
        this.f37487d = j.c(context, R.attr.motionDurationShort3, 150);
        this.f37488e = j.c(context, R.attr.motionDurationShort2, 100);
    }
}
