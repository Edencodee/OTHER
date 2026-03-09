/****************************************************************************
** Meta object code from reading C++ file 'serialmsg.h'
**
** Created by: The Qt Meta Object Compiler version 67 (Qt 5.9.0)
**
** WARNING! All changes made in this file will be lost!
*****************************************************************************/

#include "../../sp200_hight_speed/sp200_hight_speed/serialmsg.h"
#include <QtCore/qbytearray.h>
#include <QtCore/qmetatype.h>
#if !defined(Q_MOC_OUTPUT_REVISION)
#error "The header file 'serialmsg.h' doesn't include <QObject>."
#elif Q_MOC_OUTPUT_REVISION != 67
#error "This file was generated using the moc from 5.9.0. It"
#error "cannot be used with the include files from this version of Qt."
#error "(The moc has changed too much.)"
#endif

QT_BEGIN_MOC_NAMESPACE
QT_WARNING_PUSH
QT_WARNING_DISABLE_DEPRECATED
struct qt_meta_stringdata_SerialMsg_t {
    QByteArrayData data[22];
    char stringdata0[239];
};
#define QT_MOC_LITERAL(idx, ofs, len) \
    Q_STATIC_BYTE_ARRAY_DATA_HEADER_INITIALIZER_WITH_OFFSET(len, \
    qptrdiff(offsetof(qt_meta_stringdata_SerialMsg_t, stringdata0) + ofs \
        - idx * sizeof(QByteArrayData)) \
    )
static const qt_meta_stringdata_SerialMsg_t qt_meta_stringdata_SerialMsg = {
    {
QT_MOC_LITERAL(0, 0, 9), // "SerialMsg"
QT_MOC_LITERAL(1, 10, 18), // "sendLinkRes_signal"
QT_MOC_LITERAL(2, 29, 0), // ""
QT_MOC_LITERAL(3, 30, 3), // "str"
QT_MOC_LITERAL(4, 34, 4), // "flag"
QT_MOC_LITERAL(5, 39, 17), // "ackMainMsg_signal"
QT_MOC_LITERAL(6, 57, 6), // "cmdStr"
QT_MOC_LITERAL(7, 64, 4), // "data"
QT_MOC_LITERAL(8, 69, 14), // "getData_signal"
QT_MOC_LITERAL(9, 84, 8), // "distance"
QT_MOC_LITERAL(10, 93, 18), // "readSerialDataSlot"
QT_MOC_LITERAL(11, 112, 17), // "connectSerialSlot"
QT_MOC_LITERAL(12, 130, 10), // "serialPort"
QT_MOC_LITERAL(13, 141, 4), // "baud"
QT_MOC_LITERAL(14, 146, 8), // "DataBits"
QT_MOC_LITERAL(15, 155, 6), // "Parity"
QT_MOC_LITERAL(16, 162, 8), // "StopBits"
QT_MOC_LITERAL(17, 171, 14), // "sendSerialSlot"
QT_MOC_LITERAL(18, 186, 10), // "sendCmdStr"
QT_MOC_LITERAL(19, 197, 15), // "setDataModeSlot"
QT_MOC_LITERAL(20, 213, 8), // "isDataOn"
QT_MOC_LITERAL(21, 222, 16) // "waitForTimerSlot"

    },
    "SerialMsg\0sendLinkRes_signal\0\0str\0"
    "flag\0ackMainMsg_signal\0cmdStr\0data\0"
    "getData_signal\0distance\0readSerialDataSlot\0"
    "connectSerialSlot\0serialPort\0baud\0"
    "DataBits\0Parity\0StopBits\0sendSerialSlot\0"
    "sendCmdStr\0setDataModeSlot\0isDataOn\0"
    "waitForTimerSlot"
};
#undef QT_MOC_LITERAL

static const uint qt_meta_data_SerialMsg[] = {

 // content:
       7,       // revision
       0,       // classname
       0,    0, // classinfo
       8,   14, // methods
       0,    0, // properties
       0,    0, // enums/sets
       0,    0, // constructors
       0,       // flags
       3,       // signalCount

 // signals: name, argc, parameters, tag, flags
       1,    2,   54,    2, 0x06 /* Public */,
       5,    2,   59,    2, 0x06 /* Public */,
       8,    1,   64,    2, 0x06 /* Public */,

 // slots: name, argc, parameters, tag, flags
      10,    0,   67,    2, 0x0a /* Public */,
      11,    6,   68,    2, 0x0a /* Public */,
      17,    1,   81,    2, 0x0a /* Public */,
      19,    1,   84,    2, 0x0a /* Public */,
      21,    0,   87,    2, 0x0a /* Public */,

 // signals: parameters
    QMetaType::Void, QMetaType::QString, QMetaType::Bool,    3,    4,
    QMetaType::Void, QMetaType::QString, QMetaType::QString,    6,    7,
    QMetaType::Void, QMetaType::Int,    9,

 // slots: parameters
    QMetaType::Void,
    QMetaType::Void, QMetaType::QString, QMetaType::Int, QMetaType::Int, QMetaType::Int, QMetaType::Int, QMetaType::Bool,   12,   13,   14,   15,   16,    4,
    QMetaType::Void, QMetaType::QString,   18,
    QMetaType::Void, QMetaType::Bool,   20,
    QMetaType::Void,

       0        // eod
};

void SerialMsg::qt_static_metacall(QObject *_o, QMetaObject::Call _c, int _id, void **_a)
{
    if (_c == QMetaObject::InvokeMetaMethod) {
        SerialMsg *_t = static_cast<SerialMsg *>(_o);
        Q_UNUSED(_t)
        switch (_id) {
        case 0: _t->sendLinkRes_signal((*reinterpret_cast< QString(*)>(_a[1])),(*reinterpret_cast< bool(*)>(_a[2]))); break;
        case 1: _t->ackMainMsg_signal((*reinterpret_cast< QString(*)>(_a[1])),(*reinterpret_cast< QString(*)>(_a[2]))); break;
        case 2: _t->getData_signal((*reinterpret_cast< int(*)>(_a[1]))); break;
        case 3: _t->readSerialDataSlot(); break;
        case 4: _t->connectSerialSlot((*reinterpret_cast< QString(*)>(_a[1])),(*reinterpret_cast< int(*)>(_a[2])),(*reinterpret_cast< int(*)>(_a[3])),(*reinterpret_cast< int(*)>(_a[4])),(*reinterpret_cast< int(*)>(_a[5])),(*reinterpret_cast< bool(*)>(_a[6]))); break;
        case 5: _t->sendSerialSlot((*reinterpret_cast< QString(*)>(_a[1]))); break;
        case 6: _t->setDataModeSlot((*reinterpret_cast< bool(*)>(_a[1]))); break;
        case 7: _t->waitForTimerSlot(); break;
        default: ;
        }
    } else if (_c == QMetaObject::IndexOfMethod) {
        int *result = reinterpret_cast<int *>(_a[0]);
        void **func = reinterpret_cast<void **>(_a[1]);
        {
            typedef void (SerialMsg::*_t)(QString , bool );
            if (*reinterpret_cast<_t *>(func) == static_cast<_t>(&SerialMsg::sendLinkRes_signal)) {
                *result = 0;
                return;
            }
        }
        {
            typedef void (SerialMsg::*_t)(QString , QString );
            if (*reinterpret_cast<_t *>(func) == static_cast<_t>(&SerialMsg::ackMainMsg_signal)) {
                *result = 1;
                return;
            }
        }
        {
            typedef void (SerialMsg::*_t)(int );
            if (*reinterpret_cast<_t *>(func) == static_cast<_t>(&SerialMsg::getData_signal)) {
                *result = 2;
                return;
            }
        }
    }
}

const QMetaObject SerialMsg::staticMetaObject = {
    { &QObject::staticMetaObject, qt_meta_stringdata_SerialMsg.data,
      qt_meta_data_SerialMsg,  qt_static_metacall, nullptr, nullptr}
};


const QMetaObject *SerialMsg::metaObject() const
{
    return QObject::d_ptr->metaObject ? QObject::d_ptr->dynamicMetaObject() : &staticMetaObject;
}

void *SerialMsg::qt_metacast(const char *_clname)
{
    if (!_clname) return nullptr;
    if (!strcmp(_clname, qt_meta_stringdata_SerialMsg.stringdata0))
        return static_cast<void*>(const_cast< SerialMsg*>(this));
    return QObject::qt_metacast(_clname);
}

int SerialMsg::qt_metacall(QMetaObject::Call _c, int _id, void **_a)
{
    _id = QObject::qt_metacall(_c, _id, _a);
    if (_id < 0)
        return _id;
    if (_c == QMetaObject::InvokeMetaMethod) {
        if (_id < 8)
            qt_static_metacall(this, _c, _id, _a);
        _id -= 8;
    } else if (_c == QMetaObject::RegisterMethodArgumentMetaType) {
        if (_id < 8)
            *reinterpret_cast<int*>(_a[0]) = -1;
        _id -= 8;
    }
    return _id;
}

// SIGNAL 0
void SerialMsg::sendLinkRes_signal(QString _t1, bool _t2)
{
    void *_a[] = { nullptr, const_cast<void*>(reinterpret_cast<const void*>(&_t1)), const_cast<void*>(reinterpret_cast<const void*>(&_t2)) };
    QMetaObject::activate(this, &staticMetaObject, 0, _a);
}

// SIGNAL 1
void SerialMsg::ackMainMsg_signal(QString _t1, QString _t2)
{
    void *_a[] = { nullptr, const_cast<void*>(reinterpret_cast<const void*>(&_t1)), const_cast<void*>(reinterpret_cast<const void*>(&_t2)) };
    QMetaObject::activate(this, &staticMetaObject, 1, _a);
}

// SIGNAL 2
void SerialMsg::getData_signal(int _t1)
{
    void *_a[] = { nullptr, const_cast<void*>(reinterpret_cast<const void*>(&_t1)) };
    QMetaObject::activate(this, &staticMetaObject, 2, _a);
}
QT_WARNING_POP
QT_END_MOC_NAMESPACE
