package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.airbnb.lottie.LottieAnimationView;

/* compiled from: FragmentOnboardingBinding.java */
/* loaded from: classes2.dex */
public abstract class en extends h1.v {
    public static final /* synthetic */ int G = 0;

    @NonNull
    public final LottieAnimationView C;

    @NonNull
    public final TextView D;

    @NonNull
    public final TextView E;
    public ol.m F;

    public en(Object obj, View view, LottieAnimationView lottieAnimationView, TextView textView, TextView textView2) {
        super(0, view, obj);
        this.C = lottieAnimationView;
        this.D = textView;
        this.E = textView2;
    }

    public abstract void n0(ol.m mVar);
}
