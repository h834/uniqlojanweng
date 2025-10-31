package jd;

import androidx.annotation.NonNull;
import com.google.android.material.internal.CheckableImageButton;

/* compiled from: CustomEndIconDelegate.java */
/* loaded from: classes2.dex */
public final class e extends l {
    public e(@NonNull com.google.android.material.textfield.a aVar) {
        super(aVar);
    }

    @Override // jd.l
    public final void r() {
        com.google.android.material.textfield.a aVar = this.f17939b;
        aVar.f9612w = null;
        CheckableImageButton checkableImageButton = aVar.f9605i;
        checkableImageButton.setOnLongClickListener(null);
        m.d(checkableImageButton, null);
    }
}
