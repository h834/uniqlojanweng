package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.m;
import v0.e0;

/* loaded from: classes2.dex */
public class CheckableImageButton extends m implements Checkable {

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f9390i = {R.attr.state_checked};

    /* renamed from: d, reason: collision with root package name */
    public boolean f9391d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f9392e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f9393f;

    /* loaded from: classes2.dex */
    public static class a extends f1.a {
        public static final Parcelable.Creator<a> CREATOR = new C0121a();

        /* renamed from: c, reason: collision with root package name */
        public boolean f9394c;

        /* renamed from: com.google.android.material.internal.CheckableImageButton$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0121a implements Parcelable.ClassLoaderCreator<a> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            public final a createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new a(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            public final Object[] newArray(int i10) {
                return new a[i10];
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            public final Object createFromParcel(@NonNull Parcel parcel) {
                return new a(parcel, null);
            }
        }

        public a(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // f1.a, android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i10) {
            parcel.writeParcelable(this.f13459a, i10);
            parcel.writeInt(this.f9394c ? 1 : 0);
        }

        public a(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f9394c = parcel.readInt() == 1;
        }
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.uniqlo.sg.catalogue.R.attr.imageButtonStyle);
        this.f9392e = true;
        this.f9393f = true;
        e0.m(this, new xc.a(this));
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f9391d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        if (this.f9391d) {
            return View.mergeDrawableStates(super.onCreateDrawableState(i10 + 1), f9390i);
        }
        return super.onCreateDrawableState(i10);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.f13459a);
        setChecked(aVar.f9394c);
    }

    @Override // android.view.View
    @NonNull
    public final Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        aVar.f9394c = this.f9391d;
        return aVar;
    }

    public void setCheckable(boolean z10) {
        if (this.f9392e != z10) {
            this.f9392e = z10;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (this.f9392e && this.f9391d != z10) {
            this.f9391d = z10;
            refreshDrawableState();
            sendAccessibilityEvent(2048);
        }
    }

    public void setPressable(boolean z10) {
        this.f9393f = z10;
    }

    @Override // android.view.View
    public void setPressed(boolean z10) {
        if (this.f9393f) {
            super.setPressed(z10);
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f9391d);
    }
}
