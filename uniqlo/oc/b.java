package oc;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.NonNull;
import com.google.android.material.chip.Chip;

/* compiled from: Chip.java */
/* loaded from: classes2.dex */
public final class b extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Chip f25773a;

    public b(Chip chip) {
        this.f25773a = chip;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, @NonNull Outline outline) {
        com.google.android.material.chip.a aVar = this.f25773a.f9160e;
        if (aVar != null) {
            aVar.getOutline(outline);
        } else {
            outline.setAlpha(0.0f);
        }
    }
}
