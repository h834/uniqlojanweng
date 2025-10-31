package i1;

import android.text.Editable;
import android.text.TextWatcher;
import i1.i;

/* compiled from: TextViewBindingAdapter.java */
/* loaded from: classes.dex */
public final class h implements TextWatcher {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i.c f16758a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h1.h f16759b;

    public h(i.c cVar, h1.h hVar) {
        this.f16758a = cVar;
        this.f16759b = hVar;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        i.c cVar = this.f16758a;
        if (cVar != null) {
            cVar.onTextChanged(charSequence, i10, i11, i12);
        }
        h1.h hVar = this.f16759b;
        if (hVar != null) {
            hVar.a();
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}
