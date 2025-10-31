package bj;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import com.skydoves.balloon.radius.RadiusLayout;
import com.skydoves.balloon.vectortext.VectorTextView;

/* compiled from: BalloonLayoutBodyBinding.java */
/* loaded from: classes2.dex */
public final class a implements b5.a {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f6828a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final FrameLayout f6829b;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f6830c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final RadiusLayout f6831d;

    /* renamed from: e, reason: collision with root package name */
    @NonNull
    public final FrameLayout f6832e;

    /* renamed from: f, reason: collision with root package name */
    @NonNull
    public final VectorTextView f6833f;

    /* renamed from: i, reason: collision with root package name */
    @NonNull
    public final FrameLayout f6834i;

    public a(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull AppCompatImageView appCompatImageView, @NonNull RadiusLayout radiusLayout, @NonNull FrameLayout frameLayout3, @NonNull VectorTextView vectorTextView, @NonNull FrameLayout frameLayout4) {
        this.f6828a = frameLayout;
        this.f6829b = frameLayout2;
        this.f6830c = appCompatImageView;
        this.f6831d = radiusLayout;
        this.f6832e = frameLayout3;
        this.f6833f = vectorTextView;
        this.f6834i = frameLayout4;
    }

    @Override // b5.a
    @NonNull
    public final View getRoot() {
        return this.f6828a;
    }
}
