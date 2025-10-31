package h1;

import android.R;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.databinding.DataBinderMapperImpl;

/* compiled from: DataBindingUtil.java */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final DataBinderMapperImpl f15062a = new DataBinderMapperImpl();

    public static <T extends v> T a(f fVar, View view, int i10) {
        return (T) f15062a.b(fVar, view, i10);
    }

    public static <T extends v> T b(f fVar, ViewGroup viewGroup, int i10, int i11) {
        int childCount = viewGroup.getChildCount();
        int i12 = childCount - i10;
        if (i12 == 1) {
            return (T) a(fVar, viewGroup.getChildAt(childCount - 1), i11);
        }
        View[] viewArr = new View[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            viewArr[i13] = viewGroup.getChildAt(i13 + i10);
        }
        return (T) f15062a.c(fVar, viewArr, i11);
    }

    public static <T extends v> T c(@NonNull Activity activity, int i10) {
        activity.setContentView(i10);
        return (T) b(null, (ViewGroup) activity.getWindow().getDecorView().findViewById(R.id.content), 0, i10);
    }
}
