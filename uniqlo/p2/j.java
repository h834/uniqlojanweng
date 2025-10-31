package p2;

import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class j implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27017a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f27018b;

    public /* synthetic */ j(Object obj, int i10) {
        this.f27017a = i10;
        this.f27018b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i10 = this.f27017a;
        Object obj3 = this.f27018b;
        switch (i10) {
            case 0:
                MediaCodecUtil.e eVar = (MediaCodecUtil.e) obj3;
                return eVar.a(obj2) - eVar.a(obj);
            default:
                Comparator comparator = (Comparator) obj3;
                Intrinsics.checkNotNullParameter(comparator, "$comparator");
                if (obj == obj2) {
                    return 0;
                }
                if (obj == null) {
                    return -1;
                }
                if (obj2 == null) {
                    return 1;
                }
                return comparator.compare(obj, obj2);
        }
    }
}
