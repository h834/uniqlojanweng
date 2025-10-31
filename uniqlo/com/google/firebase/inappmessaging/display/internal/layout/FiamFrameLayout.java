package com.google.firebase.inappmessaging.display.internal.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import zf.a;

/* loaded from: classes2.dex */
public class FiamFrameLayout extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public a f9896a;

    public FiamFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Boolean a10 = this.f9896a.a(keyEvent);
        if (a10 != null) {
            return a10.booleanValue();
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public void setDismissListener(View.OnClickListener onClickListener) {
        this.f9896a = new a(this, onClickListener);
    }
}
