```mermaid
classDiagram
    class Drawable {
        <<interface>>
        +draw() void
    }
    class LaserPointer {
        <<interface>>
        +laserPointer() void
    }
    class StorageMedia {
        <<interface>>
        +storageMedia() void
    }
    class UsbFlash {
        -String nama
        -int kapasitasGB
        +storageMedia() void
    }
    class Gun {
        -String nama
        +laserPointer() void
    }
    class Ballpoint {
        -String nama
        -int kapasitasGB
        +draw() void
        +laserPointer() void
        +storageMedia() void
    }
    class Main {
        +main(args String[]) void
    }

    UsbFlash ..|> StorageMedia : implements
    Gun ..|> LaserPointer : implements
    Ballpoint ..|> Drawable : implements
    Ballpoint ..|> LaserPointer : implements
    Ballpoint ..|> StorageMedia : implements
    Main ..> UsbFlash
    Main ..> Gun
    Main ..> Ballpoint
```
