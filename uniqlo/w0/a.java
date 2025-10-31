package w0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.NonNull;

/* compiled from: AccessibilityClickableSpanCompat.java */
/* loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* renamed from: a, reason: collision with root package name */
    public final int f33705a;

    /* renamed from: b, reason: collision with root package name */
    public final f f33706b;

    /* renamed from: c, reason: collision with root package name */
    public final int f33707c;

    public a(int i10, @NonNull f fVar, int i11) {
        this.f33705a = i10;
        this.f33706b = fVar;
        this.f33707c = i11;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(@NonNull View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f33705a);
        this.f33706b.f33709a.performAction(this.f33707c, bundle);
    }
}
