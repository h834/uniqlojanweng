package i9;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatTextView;
import com.airbnb.lottie.LottieAnimationView;

/* compiled from: LibPaymentFragmentOnboardingContentBinding.java */
/* loaded from: classes.dex */
public abstract class a2 extends h1.v {
    public static final /* synthetic */ int J = 0;

    @NonNull
    public final LottieAnimationView C;

    @NonNull
    public final FrameLayout D;

    @NonNull
    public final AppCompatButton E;

    @NonNull
    public final AppCompatTextView F;

    @NonNull
    public final AppCompatTextView G;
    public r9.b H;
    public r9.d I;

    public a2(Object obj, View view, LottieAnimationView lottieAnimationView, FrameLayout frameLayout, AppCompatButton appCompatButton, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        super(3, view, obj);
        this.C = lottieAnimationView;
        this.D = frameLayout;
        this.E = appCompatButton;
        this.F = appCompatTextView;
        this.G = appCompatTextView2;
    }

    public abstract void n0(r9.b bVar);

    public abstract void o0(r9.d dVar);
}
