package com.google.firebase.inappmessaging.display.internal.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import androidx.cardview.widget.CardView;
import zf.a;

/* loaded from: classes2.dex */
public class FiamCardView extends CardView {

    /* renamed from: p, reason: collision with root package name */
    public a f9895p;

    public FiamCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Boolean a10 = this.f9895p.a(keyEvent);
        if (a10 != null) {
            return a10.booleanValue();
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public void setDismissListener(View.OnClickListener onClickListener) {
        this.f9895p = new a(this, onClickListener);
    }
}
