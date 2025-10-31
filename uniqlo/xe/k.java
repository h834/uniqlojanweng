package xe;

import java.io.File;
import java.io.FilenameFilter;
import java.nio.charset.Charset;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class k implements FilenameFilter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35597a;

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        switch (this.f35597a) {
            case 0:
                return str.startsWith(".ae");
            default:
                Charset charset = df.b.f11940e;
                return str.startsWith("event");
        }
    }
}
