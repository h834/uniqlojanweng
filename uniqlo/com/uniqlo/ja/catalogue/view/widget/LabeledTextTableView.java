package com.uniqlo.ja.catalogue.view.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.gridlayout.widget.GridLayout;
import com.uniqlo.sg.catalogue.R;
import ep.h;
import h1.g;
import h1.v;
import ij.cy;
import ij.ey;
import ij.gy;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yr.d;
import yr.e;

/* compiled from: LabeledTextTableView.kt */
@Metadata
/* loaded from: classes2.dex */
public final class LabeledTextTableView extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final d f11122a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LabeledTextTableView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f11122a = e.a(new h(context, this));
    }

    private final cy getBinding() {
        return (cy) this.f11122a.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setContents(List<Pair<String, String>> list) {
        getBinding().C.removeAllViews();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                String str = (String) pair.f21784a;
                String str2 = (String) pair.f21785b;
                LayoutInflater from = LayoutInflater.from(getContext());
                GridLayout timeContainer = getBinding().C;
                Intrinsics.checkNotNullExpressionValue(timeContainer, "timeContainer");
                int i10 = gy.D;
                DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
                ((gy) v.Y(from, R.layout.view_store_detail_time_label, timeContainer, true, null)).n0(str);
                int i11 = ey.D;
                ((ey) v.Y(from, R.layout.view_store_detail_time_content, timeContainer, true, null)).n0(str2);
            }
        }
    }
}
